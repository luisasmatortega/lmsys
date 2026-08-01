-- V34__add_category_flags_and_custom_value.sql

ALTER TABLE material_categories
    ADD COLUMN is_active BOOLEAN NOT NULL DEFAULT TRUE,
    ADD COLUMN display_order INT NOT NULL DEFAULT 999;

ALTER TABLE materials
    ADD COLUMN custom_category_value VARCHAR(200);
