-- V26__create_learning_unit_purpose_joins.sql


-- Área competences  by the unit
CREATE TABLE IF NOT EXISTS learning_unit_area_competences (
    id BIGINT PRIMARY KEY,
    learning_unit_id BIGINT NOT NULL REFERENCES learning_units(id) ON DELETE CASCADE,
    area_competence_id BIGINT NOT NULL REFERENCES area_competences(id) ON DELETE RESTRICT,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_area_competence_per_unit UNIQUE (learning_unit_id, area_competence_id)
);

CREATE INDEX IF NOT EXISTS idx_luac_learning_unit_id ON learning_unit_area_competences(learning_unit_id);
CREATE INDEX IF NOT EXISTS idx_luac_area_competence_id ON learning_unit_area_competences(area_competence_id);


-- Transversal competences by the unit
CREATE TABLE IF NOT EXISTS learning_unit_transversal_competences (
    id BIGINT PRIMARY KEY,
    learning_unit_id BIGINT NOT NULL REFERENCES learning_units(id) ON DELETE CASCADE,
    transversal_competence_id  BIGINT NOT NULL REFERENCES transversal_competences(id) ON DELETE RESTRICT,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_transversal_competence_per_unit
    UNIQUE (learning_unit_id, transversal_competence_id)
);

CREATE INDEX IF NOT EXISTS idx_lutc_learning_unit_id ON learning_unit_transversal_competences(learning_unit_id);
CREATE INDEX IF NOT EXISTS idx_lutc_transversal_competence_id
    ON learning_unit_transversal_competences(transversal_competence_id);


-- Desempeños de grado by the unit (area performances)
CREATE TABLE IF NOT EXISTS learning_unit_area_performances (
    id BIGSERIAL PRIMARY KEY,
    learning_unit_id BIGINT NOT NULL REFERENCES learning_units(id) ON DELETE CASCADE,
    area_performance_id BIGINT NOT NULL REFERENCES area_performances(id) ON DELETE RESTRICT,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_area_performance_per_unit UNIQUE (learning_unit_id, area_performance_id)
);

CREATE INDEX IF NOT EXISTS idx_luap_learning_unit_id ON learning_unit_area_performances(learning_unit_id);
CREATE INDEX IF NOT EXISTS idx_luap_area_performance_id ON learning_unit_area_performances(area_performance_id);


-- Enfoques transversales by the unit
CREATE TABLE IF NOT EXISTS learning_unit_approaches (
    id BIGINT PRIMARY KEY,
    learning_unit_id BIGINT NOT NULL REFERENCES learning_units(id) ON DELETE CASCADE,
    approach_id BIGINT NOT NULL REFERENCES approaches(id) ON DELETE RESTRICT,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_approach_per_unit UNIQUE (learning_unit_id, approach_id)
);

CREATE INDEX IF NOT EXISTS idx_lua_learning_unit_id ON learning_unit_approaches(learning_unit_id);
CREATE INDEX IF NOT EXISTS idx_lua_approach_id ON learning_unit_approaches(approach_id);