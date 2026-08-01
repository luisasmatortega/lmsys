-- V14__alter_lesson_plans_add_area_and_grade.sql

ALTER TABLE lesson_plans
    ADD COLUMN IF NOT EXISTS area_id BIGINT REFERENCES curricular_areas(id) ON DELETE RESTRICT,
    ADD COLUMN IF NOT EXISTS grade_level_id BIGINT REFERENCES grade_levels(id) ON DELETE RESTRICT;

CREATE INDEX IF NOT EXISTS idx_lesson_plans_area_id ON lesson_plans (area_id);
CREATE INDEX IF NOT EXISTS idx_lesson_plans_grade_level_id ON lesson_plans (grade_level_id);


-- Business rule: the chosen (area, grade) pair must exist in area_grade_levels.
ALTER TABLE lesson_plans
    ADD CONSTRAINT lesson_plan_area_grade_valid
    FOREIGN KEY (area_id, grade_level_id)
    REFERENCES area_grade_levels (area_id, grade_level_id)


