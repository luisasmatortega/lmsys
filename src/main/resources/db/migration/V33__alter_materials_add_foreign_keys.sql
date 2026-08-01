-- V33__alter_materials_add_foreign_keys.sql

ALTER TABLE materials
DROP COLUMN category;

ALTER TABLE materials
    ADD COLUMN category_id BIGINT NOT NULL REFERENCES material_categories ON DELETE RESTRICT,
    ADD COLUMN curricular_area_id  BIGINT NOT NULL REFERENCES curricular_areas ON DELETE RESTRICT,
    ADD CONSTRAINT unique_material_per_category_and_area  UNIQUE (name, category_id, curricular_area_id);

CREATE INDEX IF NOT EXISTS idx_materials_category_id ON materials(category_id);
CREATE INDEX IF NOT EXISTS idx_materials_curricular_area_id ON materials(curricular_area_id);