CREATE TABLE categories (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(120) NOT NULL,
    color VARCHAR(20) NOT NULL
);

CREATE TABLE transactions (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    amount NUMERIC(12, 2) NOT NULL,
    spent_on DATE NOT NULL,
    type VARCHAR(20) NOT NULL,
    category_id BIGINT NOT NULL REFERENCES categories(id)
);

INSERT INTO categories (name, color) VALUES
('Food', '#FFB703'),
('Transport', '#8ECAE6'),
('Rent', '#FB8500'),
('Salary', '#52B788'),
('Shopping', '#D4A373');
