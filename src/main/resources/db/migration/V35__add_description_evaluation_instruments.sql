-- V35__add_description_evaluation_instruments.sql

ALTER TABLE evaluation_instruments
    ADD COLUMN description TEXT,
    ADD COLUMN is_active BOOLEAN NOT NULL DEFAULT TRUE,
    ADD COLUMN display_order INT NOT NULL DEFAULT 999;