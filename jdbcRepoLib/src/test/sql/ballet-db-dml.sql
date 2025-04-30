-- Ballet Schools
INSERT INTO balletSchools (name, location)
VALUES ('Escola Nacional de Dança','Lisboa'),
       ('Academia Clássica', 'Porto');


INSERT INTO dancers (name, age, role, experienceYears, ballet_School_id, style)
VALUES
    ('Clara', 18, 'Principal', 5, 1, 'CLASSICAL'),
    ('Lucas', 21, 'Soloist', 7, 1, 'CONTEMPORARY'),
    ('Ana', 20, 'Corps de Ballet', 3, 2, 'JAZZ'),
    ('Felipe', 22, 'Principal', 6, 2, 'BALLET'),
    ('Mariana', 19, 'Soloist', 4, 1, 'HIP_HOP');

-- Shows
-- Assumindo que os IDs dos bailarinos já estão inseridos (1, 2, etc.)
INSERT INTO shows (title, date, duration, ballet_school_id, level)
VALUES
    ('Lago dos Cisnes', '2025-05-01', 120, 1, 'ADVANCED'),
    ('O Quebra-Nozes', '2025-06-15', 110, 2, 'ADVANCED'),
    ('Giselle', '2025-07-20', 105, 1, 'BEGINNER'),
    ('Dom Quixote', '2025-08-10', 130, 2, 'BEGINNER');

