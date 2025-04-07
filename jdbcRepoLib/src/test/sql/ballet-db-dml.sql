
-- Dancers
INSERT INTO dancer (name, age, role, experienceYears, style)
VALUES ('Clara', 18, 'Principal', 5, 'CLASSICAL'),
       ('Lucas', 21, 'Soloist', 7, 'CONTEMPORARY'),
       ('Maya', 19, 'Corps de Ballet', 3, 'BALLET'),
       ('Tiago', 25, 'Principal', 9, 'BALLET'),
       ('Inês', 20, 'Soloist', 6, 'CLASSICAL'),
       ('Miguel', 22, 'Corps de Ballet', 4, 'CONTEMPORARY');

-- Shows
INSERT INTO show (title, date, duration, level)
VALUES ('Lago dos Cisnes',     '2025-05-01', 120, 'ADVANCED'),
       ('O Quebra-Nozes',      '2025-06-15', 110, 'ADVANCED'),
       ('Giselle',             '2025-07-20', 105, 'BEGINNER'),
       ('Dom Quixote',         '2025-08-10', 130, 'BEGINNER');

/*
-- Ballet Schools
INSERT INTO balletSchool (name, location)
VALUES ('Escola Nacional de Dança', 'Lisboa'),
       ('Academia Clássica',         'Porto');


-- pt.isel.ballet.Show performers
INSERT INTO show_performer (show_id, dancer_id)
VALUES (201, 101), (201, 102), (202, 103);

-- Ballet School dancers
INSERT INTO balletSchool_dancer (school_id, dancer_id)
VALUES (1, 1), (1, 2);

-- Ballet School shows
INSERT INTO balletSchool_show (school_id, show_id)
VALUES (1, 1), (1, 2);

 */