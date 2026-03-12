# Monetization Structure

This module defines the new AI Plus plan limits and usage-enforcement primitives.

## Free plan default for Google Play new users

New users onboarded from Google Play should be assigned `PlanName.FREE` by default.

Free plan constraints:
- 10 text chat messages per **week**
- 0 image credits
- 0 video credits
- premium tools disabled
- weekly remaining messages available via `weekly_remaining_messages_label(...)`
- paywall trigger via `message_usage_decision(...).show_paywall`

## Paid plans

- Basic: 1000 messages/month, 15 image credits, 0 video credits
- Pro: 3000 messages/month, 80 image credits, 12 video credits
- Ultra: 8000 messages/month, 200 image credits, 35 video credits

## Weekly tracking strategy

Use `week_period_key()` to partition free usage into ISO week buckets (example: `2026-W11`).
This key is intended to be persisted alongside usage counters so weekly reset behavior is deterministic.

The SQL table in `usage_schema.sql` stores counters by `(user_id, plan_name, period_type, period_key)`.
