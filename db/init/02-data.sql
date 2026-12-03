-- Роли и admin/admin123 создаёт DataInitializer при старте приложения.
INSERT INTO income_type (name, tax_rate) VALUES
    ('Заработная плата', 13.00),
    ('Аренда имущества', 13.00),
    ('Дивиденды', 15.00);

INSERT INTO taxpayer (full_name, inn, children) VALUES
    ('Иванов Иван Иванович', '770112345678', 2),
    ('Петрова Анна Сергеевна', '5001234567', 0);

INSERT INTO income (taxpayer_id, income_type_id, amount, year) VALUES
    (1, 1, 1200000.00, 2024),
    (1, 3, 50000.00, 2024),
    (2, 1, 800000.00, 2024);

INSERT INTO deduction (taxpayer_id, kind, amount, year) VALUES
    (1, 'Стандартный вычет на детей', 5000.00, 2024);
