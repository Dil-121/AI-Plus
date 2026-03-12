-- Usage ledger with explicit period key, designed for weekly free-limit enforcement
-- and monthly paid-plan quotas.
CREATE TABLE IF NOT EXISTS user_usage_counters (
    user_id TEXT NOT NULL,
    plan_name TEXT NOT NULL,
    period_type TEXT NOT NULL,  -- week | month
    period_key TEXT NOT NULL,   -- e.g. 2026-W11 or 2026-03
    text_messages_used INTEGER NOT NULL DEFAULT 0,
    image_credits_used INTEGER NOT NULL DEFAULT 0,
    video_credits_used INTEGER NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (user_id, plan_name, period_type, period_key)
);

CREATE INDEX IF NOT EXISTS idx_user_usage_lookup
    ON user_usage_counters (user_id, period_type, period_key);
