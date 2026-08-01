-- V30__session_outline_lesson_plan_consistency_constraint_triggers.sql

CREATE OR REPLACE FUNCTION validate_session_outline_matches_lesson_plan()
RETURNS TRIGGER AS
$$
DECLARE
       v_lesson_plan_unit_id BIGINT;
BEGIN
    -- session outline not linked to any lesson plan
    IF NEW.lesson_plan_id IS NULL THEN
       RETURN NEW;
    END IF;

    SELECT learning_unit_id INTO v_lesson_plan_unit_id
    FROM lesson_plans
    WHERE id = NEW.lesson_plan_id;

    -- Lesson plan not linked to any session outline
    IF v_lesson_plan_unit_id IS NULL THEN
       RETURN NEW;
    END IF;

    IF v_lesson_plan_unit_id IS DISTINCT FROM NEW.learning_unit_id THEN
       RAISE EXCEPTION
       'Session outline points to lesson_plan % (unit=%) but its own unit=%',
       NEW.lesson_plan_id, v_lesson_plan_unit_id, NEW.learning_unit_id;
    END IF;

    RETURN NEW;
END;
$$
    LANGUAGE plpgsql;

CREATE CONSTRAINT TRIGGER trg_validate_session_outline_matches_lesson_plan
       AFTER INSERT OR UPDATE ON session_outlines
        DEFERRABLE INITIALLY DEFERRED
        FOR EACH ROW EXECUTE FUNCTION validate_session_outline_matches_lesson_plan();


CREATE OR REPLACE FUNCTION validate_lesson_plan_matches_session_outline()
RETURNS TRIGGER AS
$$
DECLARE
       v_outline_unit_id BIGINT;
BEGIN
    SELECT learning_unit_id INTO v_outline_unit_id
    FROM session_outlines
    WHERE lesson_plan_id = NEW.id;

    -- No outline links to this lesson plan → nothing to enforce
    IF v_outline_unit_id IS NULL THEN
        RETURN NEW;
    END IF;

    IF v_outline_unit_id IS DISTINCT FROM NEW.learning_unit_id THEN
       RAISE EXCEPTION
       'Cannot set lesson_plan % to unit=% because an outline linked to it has unit=%',
       NEW.id, NEW.learning_unit_id, v_outline_unit_id;
    END IF;

    RETURN NEW;
END;
$$
LANGUAGE plpgsql;

CREATE CONSTRAINT TRIGGER tgr_validate_lesson_plan_matches_session_outline
       AFTER UPDATE ON lesson_plans
       DEFERRABLE INITIALLY DEFERRED
       FOR EACH ROW EXECUTE FUNCTION validate_lesson_plan_matches_session_outline();