
-- Dancers
INSERT INTO dancer (name, age, role, experienceYears, ballet_School_id, style)
VALUES ('Clara', 18, 'Principal', 5, 1, 'CLASSICAL'),
       ('Lucas', 21, 'Soloist', 7, 1,'CONTEMPORARY'),
       ('Maya', 19, 'Corps de Ballet', 3, 2, 'BALLET'),
       ('Tiago', 25, 'Principal', 9, 2,'BALLET'),
       ('Inês', 20, 'Soloist', 6, 1,'CLASSICAL'),
       ('Miguel', 22, 'Corps de Ballet', 4, 2,'CONTEMPORARY');

-- Shows
INSERT INTO show (title, date, duration, ballet_School_id, level)
VALUES ('Lago dos Cisnes',     '2025-05-01', 120, 1, 'ADVANCED'),
       ('O Quebra-Nozes',      '2025-06-15', 110, 1,'ADVANCED'),
       ('Giselle',             '2025-07-20', 105, 2,'BEGINNER'),
       ('Dom Quixote',         '2025-08-10', 130, 2,'BEGINNER');


-- Ballet Schools
INSERT INTO balletSchool (name, location)
VALUES ('Escola Nacional de Dança','Lisboa'),
       ('Academia Clássica', 'Porto');
