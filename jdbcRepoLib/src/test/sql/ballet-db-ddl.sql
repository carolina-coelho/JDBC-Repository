
-- Enum para DanceStyle
CREATE TYPE dance_style AS ENUM ('CLASSICAL', 'CONTEMPORARY', 'JAZZ', 'HIP_HOP', 'BALLET');

-- Enum para ShowLevel
CREATE TYPE show_level AS ENUM ('BEGINNER', 'INTERMEDIATE', 'ADVANCED', 'PROFESSIONAL');
-----------
-- Dancer table
CREATE TABLE dancer
(
     id              SERIAL PRIMARY KEY,
     name            VARCHAR(32) NOT NULL,
     age             INT NOT NULL,
     role            VARCHAR(32) NOT NULL,
     experienceYears INT NOT NULL,
     style           VARCHAR(32)
);
-- pt.isel.ballet.Show table
CREATE TABLE show
(
     id       SERIAL PRIMARY KEY,
     title    VARCHAR(64) NOT NULL,
     date     DATE NOT NULL,
     duration INT NOT NULL,
     level    VARCHAR(64)
);

/*

-- Association between show and dancer (now uses IDs)
CREATE TABLE show_performer
(
    show_id   INT NOT NULL REFERENCES show(id) ON DELETE CASCADE,
    dancer_id INT NOT NULL REFERENCES dancer(id) ON DELETE CASCADE,
    PRIMARY KEY (show_id, dancer_id)
);

-- Ballet school table
CREATE TABLE balletSchool
(
    id       SERIAL PRIMARY KEY,
    name     VARCHAR(32) NOT NULL,
    location VARCHAR(32) NOT NULL
);

-- Association between ballet school and dancers
CREATE TABLE balletSchool_dancer
(
    school_id INT NOT NULL REFERENCES balletSchool(id) ON DELETE CASCADE,
    dancer_id INT NOT NULL REFERENCES dancer(id) ON DELETE CASCADE,
    PRIMARY KEY (school_id, dancer_id)
);

-- Association between ballet school and shows
CREATE TABLE balletSchool_show
(
    school_id INT NOT NULL REFERENCES balletSchool(id) ON DELETE CASCADE,
    show_id   INT NOT NULL REFERENCES show(id) ON DELETE CASCADE,
    PRIMARY KEY (school_id, show_id)
);

 */




