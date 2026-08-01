-- V22__lesson_plan_performance_integrity_triggers.sql

CREATE OR REPLACE FUNCTION validate_lesson_plan_area_performance_grade()
RETURNS TRIGGER AS
$$
DECLARE
       v_section_grade_id BIGINT;
       v_performance_grade_id BIGINT;
BEGIN
    -- the grade level of the lesson plan's section
    SELECT s.grade_level_id
    INTO v_section_grade_id
    FROM lesson_plans lp
    JOIN sections s ON s.id = lp.sections.id
    WHERE lp.id = NEW.lesson_plan_id;

    -- the grade level of the chosen area performance section
    SELECT grade_level_id
    INTO v_performance_grade_id
    FROM area_performances ap
    WHERE id = NEW.ap_id;

    IF v_section_grade_id IS DISTINCT FROM v_performance_grade_id THEN
        RAISE EXCEPTION
        'Area performance % (grade_level_id=%) does not match the lesson plan section grade_level_id=%',
        NEW.area_perfomance_id, v_performance_grade_id, v_section_grade_id;
    END IF;

    RETURN NEW;
END;
$$
    LANGUAGE plpgsql;

CREATE TRIGGER trg_validate_lp_area_performance_grade
    BEFORE INSERT OR UPDATE OF area_performance_id
    ON lesson_plan_area_performances
    FOR EACH ROW EXECUTE FUNCTION validate_lesson_plan_area_performance_grade();



CREATE OR REPLACE FUNCTION validate_lesson_plan_transversal_performance_grade()
RETURNS TRIGGER AS
$$
DECLARE
    v_section_grade_id BIGINT;
    v_performance_grade_id BIGINT;
BEGIN
    -- the grade level of the lesson plan's section
    SELECT s.grade_level_id
    INTO v_section_grade_id
    FROM lesson_plans lp
        JOIN sections s ON s.id = lp.sections.id
    WHERE lp.id = NEW.lesson_plan_id;

    -- the grade level of the chosen transversal performance section
    SELECT grade_level_id
    INTO v_performance_grade_id
    FROM transversal_performances tp
    WHERE id = NEW.tp_id;

    -- enforce match only when the performance is grade-specific.
    IF v_performance_grade_id IS NOT NULL
       AND v_performance_grade_id IS DISTINCT FROM v_section_grade_id THEN
        RAISE EXCEPTION
        'Transversal performance % (grade_level_id=%) does not match the lesson plan section grade_level_id=%',
        NEW.transversal_perfomance_id, v_performance_grade_id, v_section_grade_id;
    END IF;

    RETURN NEW;
END;
$$
LANGUAGE plpgsql;

CREATE TRIGGER trg_validate_lp_transversal_performance_grade
    BEFORE INSERT OR UPDATE OF transversal_performance_id
    ON lesson_plan_transversal_performances
    FOR EACH ROW EXECUTE FUNCTION validate_lesson_plan_transversal_performance_grade();
