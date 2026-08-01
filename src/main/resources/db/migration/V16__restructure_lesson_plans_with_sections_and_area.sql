-- V16__restructure_lesson_plans_with_sections_and_area.sql

ALTER TABLE lesson_plans
    ADD COLUMN IF NOT EXISTS section_id BIGINT REFERENCES sections (id) ON DELETE RESTRICT,
    ADD COLUMN IF NOT EXISTS area_id BIGINT REFERENCES curricular_areas (id) ON DELETE RESTRICT;

TRUNCATE TABLE lesson_plans RESTART IDENTITY CASCADE;

ALTER TABLE lesson_plans
    DROP CONSTRAINT IF EXISTS unique_lesson_plan_schedule;

ALTER TABLE lesson_plans
    DROP COLUMN IF EXISTS school_context_id,
    DROP COLUMN IF EXISTS lesson_plan_cycle,
    DROP COLUMN IF EXISTS year_group,
    DROP COLUMN IF EXISTS class_form;

ALTER TABLE lesson_plans
    ALTER COLUMN section_id SET NOT NULL,
    ALTER COLUMN area_id SET NOT NULL;


ALTER TABLE lesson_plans
    ADD CONSTRAINT unique_lesson_plan_in_section_area_unit
    UNIQUE (section_id, area_id, unit, lesson_number);

CREATE INDEX IF NOT EXISTS idx_lesson_plans_section_id ON lesson_plans (section_id);
CREATE INDEX IF NOT EXISTS idx_lesson_plans_area_id ON lesson_plans (area_id);