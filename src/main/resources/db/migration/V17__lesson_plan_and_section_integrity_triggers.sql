-- V17__lesson_plan_and_section_integrity_triggers.sql

-- ============================================================================
-- VALIDATION TRIGGER
-- Ensures the lesson plan's area is taught at its assigned grade level.
-- If the combination exists in area_grade_levels.
-- ============================================================================
CREATE OR REPLACE FUNCTION validate_lesson_plan_area_grade()
RETURNS TRIGGER AS
$$
DECLARE
v_section_grade_id BIGINT;
BEGIN
    -- section's grade level
SELECT grade_level_id
INTO v_section_grade_id
FROM sections
WHERE id = NEW.section_id;

IF v_section_grade_id IS NULL THEN
        RAISE EXCEPTION 'Section % does not exist', NEW.section_id;
END IF;

    -- area and that grade are a valid combination
    IF NOT EXISTS (
       SELECT 1
       FROM area_grade_levels
       WHERE area_id = NEW.area_id
       AND grade_level_id = v_section_grade_id
    ) THEN
       RAISE EXCEPTION
       'Area % is not offered at the grade level of section % (grade_level_id=%)',
       NEW.area_id, NEW.section_id, v_section_grade_id;
END IF;

RETURN NEW;
END;
$$

LANGUAGE plpgsql;

CREATE TRIGGER tgr_validate_lp_area_grade
    BEFORE INSERT OR UPDATE OF section_id, area_id ON lesson_plans
    FOR EACH ROW EXECUTE FUNCTION validate_lesson_plan_area_grade();


-- ============================================================================
-- Integrity guardrail on the sections table
-- it stops anyone from changing a classroom section's grade level if there
-- are already lesson plans created for that section.
-- ============================================================================
CREATE OR REPLACE FUNCTION prevent_section_grade_change_when_in_use()
RETURNS TRIGGER AS
$$
BEGIN
    IF OLD.grade_level_id IS DISTINCT FROM NEW.grade_level_id AND EXISTS (
       SELECT 1 FROM lesson_plans WHERE section_id = OLD.id
    ) THEN
       RAISE EXCEPTION
       'Cannot change grade_level_id of section % because it already has lesson plans. Delete or reassign them first.',
       OLD.id;
END IF;
RETURN NEW;
END;
$$
LANGUAGE plpgsql;

CREATE TRIGGER trg_section_grade_change_guard
    BEFORE UPDATE OF grade_level_id ON sections
    FOR EACH ROW EXECUTE FUNCTION prevent_section_grade_change_when_in_use();
