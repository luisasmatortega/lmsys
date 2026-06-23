--------------------------------------------------------------------------------
-- 1. INDEPENDENT LOOKUP TABLES
--------------------------------------------------------------------------------

CREATE TABLE IF NOT EXISTS school_contexts (
    id BIGSERIAL PRIMARY KEY,
    ugel SMALLINT NOT NULL CHECK (ugel BETWEEN 1 AND 8),
    educational_institution VARCHAR(255) NOT NULL,
    headteacher VARCHAR(255) NOT NULL,
    teacher VARCHAR(255) NOT NULL,

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_school_teacher_context UNIQUE (ugel, educational_institution, teacher)
);

CREATE TABLE IF NOT EXISTS competences (
    id BIGSERIAL PRIMARY KEY,
    competence_description TEXT NOT NULL UNIQUE,
    competence_type VARCHAR(50) NOT NULL CHECK (competence_type IN ('DEL_AREA', 'TRANSVERSAL')),
    evidence TEXT,

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_competence_description UNIQUE (competence_description)
);

CREATE TABLE IF NOT EXISTS evaluation_instruments (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_instrument_name UNIQUE (name)
);

CREATE TABLE IF NOT EXISTS materials (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    category VARCHAR(50),

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_material_name UNIQUE (name)
);

--------------------------------------------------------------------------------
-- 2. CORE DOMAIN TABLES & DIRECT DEPENDENTS
--------------------------------------------------------------------------------

CREATE TABLE IF NOT EXISTS skills (
    id BIGSERIAL PRIMARY KEY,
    competence_id BIGINT REFERENCES competences(id) ON DELETE CASCADE,
    description TEXT NOT NULL,

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_skill_per_competence UNIQUE (competence_id, description)
);

CREATE TABLE IF NOT EXISTS lesson_plans (
    id BIGSERIAL PRIMARY KEY,
    school_context_id BIGINT REFERENCES school_contexts(id) ON DELETE SET NULL,
    lesson_plan_cycle SMALLINT CHECK (lesson_plan_cycle BETWEEN 1 AND 8),
    year_group SMALLINT,
    class_form VARCHAR(50),
    unit SMALLINT CHECK (unit BETWEEN 1 AND 8),
    lesson_number SMALLINT CHECK (lesson_number BETWEEN 1 AND 8),
    hours SMALLINT CHECK (hours BETWEEN 1 AND 10),
    lesson_plan_date DATE NOT NULL,

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_lesson_plan_schedule UNIQUE (school_context_id, year_group, class_form, unit, lesson_number, lesson_plan_date)
);

--------------------------------------------------------------------------------
-- 3. LESSON PLAN DEPENDENT DETAILS (ONE-TO-MANY)
--------------------------------------------------------------------------------

CREATE TABLE IF NOT EXISTS approaches (
    id BIGSERIAL PRIMARY KEY,
    lesson_plan_id BIGINT REFERENCES lesson_plans(id) ON DELETE CASCADE,
    description TEXT NOT NULL,
    approach_values TEXT NOT NULL,
    observable_behaviour TEXT NOT NULL,

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS learning_objectives (
    id BIGSERIAL PRIMARY KEY,
    lesson_plan_id BIGINT REFERENCES lesson_plans(id) ON DELETE CASCADE,
    learning_objective_type VARCHAR(40) CHECK (learning_objective_type IN ('UNIT', 'SESSION')),
    title TEXT NOT NULL,
    purpose TEXT NOT NULL,

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS lesson_plan_preparation_details (
    id BIGSERIAL PRIMARY KEY,
    lesson_plan_id BIGINT REFERENCES lesson_plans(id) ON DELETE CASCADE,
    preparation_detail_type VARCHAR(50) CHECK (preparation_detail_type IN ('PRE_SESSION_TASK', 'REFERENCE')),
    content TEXT NOT NULL,

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS pedagogical_observations (
    id BIGSERIAL PRIMARY KEY,
    lesson_plan_id BIGINT REFERENCES lesson_plans(id) ON DELETE CASCADE,
    observation_type VARCHAR(50) CHECK (observation_type IN ('DUA_ADAPTATION', 'SPECIAL_NEEDS', 'TEACHER_REFLECTION')),
    label VARCHAR(255) NOT NULL,
    content TEXT,

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

--------------------------------------------------------------------------------
-- 4. TEACHING SEQUENCE SUBSYSTEM
--------------------------------------------------------------------------------

CREATE TABLE IF NOT EXISTS teaching_sequence_parts (
    id BIGSERIAL PRIMARY KEY,
    lesson_plan_id BIGINT REFERENCES lesson_plans(id) ON DELETE CASCADE,
    teaching_sequence_part_type VARCHAR(20) CHECK (teaching_sequence_part_type IN ('INICIO', 'DESARROLLO', 'CIERRE')),
    duration_minutes SMALLINT CHECK (duration_minutes BETWEEN 1 AND 90),
    teaching_sequence_content TEXT,
    sort_order SMALLINT,

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_sequence_part_per_lesson_plan UNIQUE (lesson_plan_id, teaching_sequence_part_type)
);

CREATE TABLE IF NOT EXISTS teaching_sequence_images (
    id BIGSERIAL PRIMARY KEY,
    part_id BIGINT REFERENCES teaching_sequence_parts(id) ON DELETE CASCADE,
    file_path TEXT NOT NULL,
    caption VARCHAR(255),
    sort_order SMALLINT DEFAULT 1,

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

--------------------------------------------------------------------------------
-- 5. COMPETENCE ASSIGNMENT & NESTED DETAILS
--------------------------------------------------------------------------------

CREATE TABLE IF NOT EXISTS lesson_plan_competences (
    id BIGSERIAL PRIMARY KEY,
    lesson_plan_id BIGINT REFERENCES lesson_plans(id) ON DELETE CASCADE,
    competence_id BIGINT REFERENCES competences(id) ON DELETE RESTRICT,
    custom_evidence TEXT,
    is_developed BOOLEAN DEFAULT FALSE,

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_competence_per_lesson_plan UNIQUE (lesson_plan_id, competence_id)
);

CREATE TABLE IF NOT EXISTS competence_instance_details (
    id BIGSERIAL PRIMARY KEY,
    lp_competence_id BIGINT REFERENCES lesson_plan_competences(id) ON DELETE CASCADE,
    competence_detail_type VARCHAR(50) CHECK (competence_detail_type IN ('LEARNING_STANDARD', 'EVALUATION_CRITERION')), -- Fixed constraint values
    description TEXT NOT NULL,

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
    );

--------------------------------------------------------------------------------
-- 6. MANY-TO-MANY JOIN TABLES
--------------------------------------------------------------------------------

CREATE TABLE IF NOT EXISTS lesson_plan_evaluation_instruments (
    lesson_plan_id BIGINT REFERENCES lesson_plans(id) ON DELETE CASCADE,
    evaluation_instrument_id BIGINT REFERENCES evaluation_instruments(id) ON DELETE RESTRICT,
    PRIMARY KEY (lesson_plan_id, evaluation_instrument_id)
);

CREATE TABLE IF NOT EXISTS lesson_plan_materials (
    lesson_plan_id BIGINT REFERENCES lesson_plans(id) ON DELETE CASCADE,
    material_id BIGINT REFERENCES materials(id) ON DELETE RESTRICT,
    PRIMARY KEY (lesson_plan_id, material_id)
);