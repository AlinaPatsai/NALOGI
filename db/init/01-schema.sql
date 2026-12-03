-- Схема восстановлена по DAO. Если в проекте уже есть schema.sql — подставь его вместо этого файла.
CREATE TABLE IF NOT EXISTS role (
    id   SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS app_user (
    id            SERIAL PRIMARY KEY,
    username      VARCHAR(30)  NOT NULL,
    email         VARCHAR(100) NOT NULL,
    password_hash VARCHAR(100) NOT NULL,
    role_id       INT NOT NULL REFERENCES role(id)
);
CREATE UNIQUE INDEX IF NOT EXISTS ux_app_user_username ON app_user (LOWER(username));
CREATE UNIQUE INDEX IF NOT EXISTS ux_app_user_email ON app_user (LOWER(email));

CREATE TABLE IF NOT EXISTS taxpayer (
    id        SERIAL PRIMARY KEY,
    full_name VARCHAR(150) NOT NULL,
    inn       VARCHAR(12)  NOT NULL UNIQUE,
    children  INT NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS income_type (
    id       SERIAL PRIMARY KEY,
    name     VARCHAR(100) NOT NULL,
    tax_rate NUMERIC(5,2) NOT NULL
);

CREATE TABLE IF NOT EXISTS income (
    id             SERIAL PRIMARY KEY,
    taxpayer_id    INT NOT NULL REFERENCES taxpayer(id) ON DELETE CASCADE,
    income_type_id INT NOT NULL REFERENCES income_type(id),
    amount         NUMERIC(14,2) NOT NULL,
    year           INT NOT NULL
);

CREATE TABLE IF NOT EXISTS deduction (
    id          SERIAL PRIMARY KEY,
    taxpayer_id INT NOT NULL REFERENCES taxpayer(id) ON DELETE CASCADE,
    kind        VARCHAR(100) NOT NULL,
    amount      NUMERIC(14,2) NOT NULL,
    year        INT NOT NULL
);

CREATE TABLE IF NOT EXISTS tax_history (
    id               SERIAL PRIMARY KEY,
    user_id          INT NOT NULL REFERENCES app_user(id) ON DELETE CASCADE,
    taxpayer_id      INT NOT NULL REFERENCES taxpayer(id) ON DELETE CASCADE,
    calc_year        INT NOT NULL,
    total_income     NUMERIC(14,2) NOT NULL,
    total_tax        NUMERIC(14,2) NOT NULL,
    total_deductions NUMERIC(14,2) NOT NULL,
    final_tax        NUMERIC(14,2) NOT NULL,
    created_at       TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
