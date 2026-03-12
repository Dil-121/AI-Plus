from __future__ import annotations

from dataclasses import dataclass
from datetime import datetime, timezone
from enum import Enum


class PlanName(str, Enum):
    FREE = "free"
    BASIC = "basic"
    PRO = "pro"
    ULTRA = "ultra"


@dataclass(frozen=True)
class PlanLimits:
    text_messages: int
    image_credits: int
    video_credits: int
    premium_tools_enabled: bool
    period: str  # "week" for free, "month" for paid


PLANS: dict[PlanName, PlanLimits] = {
    PlanName.FREE: PlanLimits(
        text_messages=10,
        image_credits=0,
        video_credits=0,
        premium_tools_enabled=False,
        period="week",
    ),
    PlanName.BASIC: PlanLimits(
        text_messages=1000,
        image_credits=15,
        video_credits=0,
        premium_tools_enabled=True,
        period="month",
    ),
    PlanName.PRO: PlanLimits(
        text_messages=3000,
        image_credits=80,
        video_credits=12,
        premium_tools_enabled=True,
        period="month",
    ),
    PlanName.ULTRA: PlanLimits(
        text_messages=8000,
        image_credits=200,
        video_credits=35,
        premium_tools_enabled=True,
        period="month",
    ),
}


@dataclass(frozen=True)
class UsageSnapshot:
    user_id: str
    plan: PlanName
    text_messages_used: int
    image_credits_used: int
    video_credits_used: int
    usage_period_key: str


@dataclass(frozen=True)
class UsageDecision:
    allowed: bool
    show_paywall: bool
    remaining: int


def week_period_key(at: datetime | None = None) -> str:
    """
    ISO week key used to cleanly partition free usage in storage.
    Example: 2026-W11
    """
    at = at or datetime.now(timezone.utc)
    year, week, _ = at.isocalendar()
    return f"{year}-W{week:02d}"


def message_usage_decision(snapshot: UsageSnapshot) -> UsageDecision:
    limits = PLANS[snapshot.plan]
    remaining = max(limits.text_messages - snapshot.text_messages_used, 0)
    allowed = remaining > 0
    return UsageDecision(
        allowed=allowed,
        show_paywall=not allowed,
        remaining=remaining,
    )


def free_plan_guardrails(plan: PlanName) -> dict[str, bool]:
    """Hard denials for costly capabilities on the free tier."""
    if plan != PlanName.FREE:
        return {
            "allow_image_generation": True,
            "allow_video_generation": True,
            "allow_premium_tools": True,
        }

    return {
        "allow_image_generation": False,
        "allow_video_generation": False,
        "allow_premium_tools": False,
    }


def weekly_remaining_messages_label(snapshot: UsageSnapshot) -> str:
    decision = message_usage_decision(snapshot)
    return f"{decision.remaining} free messages left this week"
