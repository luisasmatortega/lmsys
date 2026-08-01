-- V24__validate_academic_period_number.sql

CREATE OR REPLACE FUNCTION validate_academic_period_number()
RETURNS TRIGGER AS
$$
DECLARE
       v_structure  VARCHAR(20);
BEGIN
    SELECT period_structure INTO v_structure
    FROM sections
    WHERE id = NEW.section_id;

    IF v_structure = 'TRIMESTRE' AND NEW.period_number > 3 THEN
       RAISE EXCEPTION 'Section % uses TRIMESTRE structure; period_number must be 1..3, got %',
       NEW.section_id, NEW.period_number;
    END IF;

    IF v_structure = 'BIMESTRE' AND NEW.period_number > 4 THEN
       RAISE EXCEPTION 'Section % uses BIMESTRE structure; period_number must be 1..4, got %',
       NEW.section_id, NEW.period_number;
    END IF;

    RETURN NEW;
END;
$$
    LANGUAGE plpgsql;

CREATE TRIGGER tgr_validate_academic_period_number
    BEFORE INSERT OR UPDATE OF section_id, period_number ON academic_periods
    FOR EACH ROW EXECUTE FUNCTION validate_academic_period_number();