-- Expand-only migration. Run before deploying the JAR that persists citation cards.
ALTER TABLE legal_ai_messages
    ADD COLUMN sources_json LONGTEXT NULL;

-- Verification:
-- SELECT COLUMN_NAME, DATA_TYPE, IS_NULLABLE
-- FROM information_schema.COLUMNS
-- WHERE TABLE_SCHEMA = DATABASE()
--   AND TABLE_NAME = 'legal_ai_messages'
--   AND COLUMN_NAME = 'sources_json';
