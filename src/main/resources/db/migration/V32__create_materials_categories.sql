-- V32__create_materials_categories.sql


CREATE TABLE IF NOT EXISTS material_categories (
    id BIGINT PRIMARY KEY,
    name VARCHAR(100) UNIQUE NOT NULL,

    description TEXT,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);





