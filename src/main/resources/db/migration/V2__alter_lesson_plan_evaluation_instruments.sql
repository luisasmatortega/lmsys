-- V2__alter_lesson_plan_evaluation_instruments.sql

ALTER TABLE lesson_plan_evaluation_instruments
DROP CONSTRAINT IF EXISTS lesson_plan_evaluation_instruments_pkey;

ALTER TABLE lesson_plan_evaluation_instruments
    ADD COLUMN id BIGSERIAL PRIMARY KEY;

ALTER TABLE lesson_plan_evaluation_instruments
    ALTER COLUMN lesson_plan_id SET NOT NULL,
ALTER COLUMN evaluation_instrument_id SET NOT NULL;

ALTER TABLE lesson_plan_evaluation_instruments
    ADD COLUMN is_selected BOOLEAN NOT NULL DEFAULT FALSE,
    ADD COLUMN created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    ADD COLUMN updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP;

ALTER TABLE lesson_plan_evaluation_instruments
    ADD CONSTRAINT unique_lesson_plan_evaluation_instrument
        UNIQUE (lesson_plan_id, evaluation_instrument_id);