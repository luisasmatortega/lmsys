-- V3__alter_lesson_plan_materials.sql

ALTER TABLE lesson_plan_materials
DROP CONSTRAINT IF EXISTS lesson_plan_materials_pkey;

ALTER TABLE lesson_plan_materials
    ADD COLUMN id BIGSERIAL PRIMARY KEY;

ALTER TABLE lesson_plan_materials
    ALTER COLUMN lesson_plan_id SET NOT NULL,
ALTER COLUMN material_id SET NOT NULL;

ALTER TABLE lesson_plan_materials
    ADD COLUMN is_selected BOOLEAN NOT NULL DEFAULT FALSE,
    ADD COLUMN quantity SMALLINT,
    ADD COLUMN notes TEXT,
    ADD COLUMN created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    ADD COLUMN updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP;

ALTER TABLE lesson_plan_materials
    ADD CONSTRAINT unique_lesson_plan_material
        UNIQUE (lesson_plan_id, material_id);