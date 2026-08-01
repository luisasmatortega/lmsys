-- V38__fix_learning_units_date_check_constraint.sql
ALTER TABLE learning_units
    DROP CONSTRAINT IF EXISTS valid_unit_dates,
    ADD CONSTRAINT valid_unit_dates CHECK (
      start_date IS NULL OR end_date IS NULL OR end_date >= start_date
    );