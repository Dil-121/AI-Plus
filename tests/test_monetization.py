from datetime import datetime, timezone
import unittest

from monetization.plans import (
    PLANS,
    PlanName,
    UsageSnapshot,
    free_plan_guardrails,
    message_usage_decision,
    week_period_key,
    weekly_remaining_messages_label,
)


class MonetizationPlanTests(unittest.TestCase):
    def test_plan_values_match_requested_structure(self) -> None:
        self.assertEqual(PLANS[PlanName.FREE].text_messages, 10)
        self.assertEqual(PLANS[PlanName.FREE].image_credits, 0)
        self.assertEqual(PLANS[PlanName.FREE].video_credits, 0)
        self.assertFalse(PLANS[PlanName.FREE].premium_tools_enabled)
        self.assertEqual(PLANS[PlanName.FREE].period, "week")

        self.assertEqual(PLANS[PlanName.BASIC].text_messages, 1000)
        self.assertEqual(PLANS[PlanName.BASIC].image_credits, 15)
        self.assertEqual(PLANS[PlanName.BASIC].video_credits, 0)

        self.assertEqual(PLANS[PlanName.PRO].text_messages, 3000)
        self.assertEqual(PLANS[PlanName.PRO].image_credits, 80)
        self.assertEqual(PLANS[PlanName.PRO].video_credits, 12)

        self.assertEqual(PLANS[PlanName.ULTRA].text_messages, 8000)
        self.assertEqual(PLANS[PlanName.ULTRA].image_credits, 200)
        self.assertEqual(PLANS[PlanName.ULTRA].video_credits, 35)

    def test_week_period_key_is_stable(self) -> None:
        key = week_period_key(datetime(2026, 3, 12, tzinfo=timezone.utc))
        self.assertEqual(key, "2026-W11")

    def test_free_limit_triggers_paywall_at_10_messages(self) -> None:
        snapshot = UsageSnapshot(
            user_id="u-1",
            plan=PlanName.FREE,
            text_messages_used=10,
            image_credits_used=0,
            video_credits_used=0,
            usage_period_key="2026-W11",
        )

        decision = message_usage_decision(snapshot)
        self.assertFalse(decision.allowed)
        self.assertTrue(decision.show_paywall)
        self.assertEqual(decision.remaining, 0)

    def test_free_remaining_messages_label(self) -> None:
        snapshot = UsageSnapshot(
            user_id="u-2",
            plan=PlanName.FREE,
            text_messages_used=4,
            image_credits_used=0,
            video_credits_used=0,
            usage_period_key="2026-W11",
        )

        self.assertEqual(
            weekly_remaining_messages_label(snapshot),
            "6 free messages left this week",
        )

    def test_free_guardrails_block_heavy_features(self) -> None:
        guardrails = free_plan_guardrails(PlanName.FREE)
        self.assertFalse(guardrails["allow_image_generation"])
        self.assertFalse(guardrails["allow_video_generation"])
        self.assertFalse(guardrails["allow_premium_tools"])


if __name__ == "__main__":
    unittest.main()
