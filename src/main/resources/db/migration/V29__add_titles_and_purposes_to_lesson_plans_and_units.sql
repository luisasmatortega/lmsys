-- V29__add_titles_and_purposes_to_lesson_plans_and_units.sql

ALTER TABLE lesson_plans
    ADD COLUMN IF NOT EXISTS purposes TEXT NOT NULL DEFAULT '',
    ADD COLUMN IF NOT EXISTS title TEXT NOT NULL DEFAULT '',
    DROP COLUMN unit;

ALTER TABLE learning_units
    ADD COLUMN IF NOT EXISTS purposes TEXT NOT NULL DEFAULT '';


ALTER TABLE lesson_plans
    ALTER COLUMN title DROP DEFAULT,
    ALTER COLUMN purposes DROP DEFAULT;

ALTER TABLE learning_units
    ALTER COLUMN purposes DROP DEFAULT;