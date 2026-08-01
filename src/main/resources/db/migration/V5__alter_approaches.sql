-- V5__alter_approaches.sql

ALTER TABLE approaches
    ADD COLUMN IF NOT EXISTS name TEXT NOT NULL DEFAULT '';

UPDATE approaches
SET name = 'approach_' || id::text
WHERE name = '' OR name IS NULL;

ALTER TABLE approaches
    DROP COLUMN IF EXISTS lesson_plan_id,
    DROP COLUMN IF EXISTS approach_values,
    DROP COLUMN IF EXISTS observable_behaviour;

ALTER TABLE approaches
    ALTER COLUMN name DROP DEFAULT;

ALTER TABLE approaches
    DROP CONSTRAINT IF EXISTS unique_approach_name ;

ALTER TABLE approaches
    ADD CONSTRAINT unique_approach_name UNIQUE (name);