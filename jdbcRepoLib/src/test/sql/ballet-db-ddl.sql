-- Enum para DanceStyle
CREATE TYPE dance_style AS ENUM ('CLASSICAL', 'CONTEMPORARY', 'JAZZ', 'HIP_HOP', 'BALLET');

-- Enum para ShowLevel
CREATE TYPE show_level AS ENUM ('BEGINNER', 'INTERMEDIATE', 'ADVANCED', 'PROFESSIONAL');
-----------
-- Ballet school table
CREATE TABLE balletSchool
(
    id       SERIAL PRIMARY KEY,
    name     VARCHAR(32) NOT NULL,
    location VARCHAR(32) NOT NULL
);

-- Dancer table
CREATE TABLE dancer
(
     id              SERIAL PRIMARY KEY,
     name            VARCHAR(32) NOT NULL,
     age             INT NOT NULL,
     role            VARCHAR(32) NOT NULL,
     experienceYears INT NOT NULL,
	 ballet_School_id  INT NOT NULL REFERENCES balletSchool (id) ON DELETE CASCADE,
     style           dance_style NOT NULL
);

-- Show table
CREATE TABLE show
(
     id       SERIAL PRIMARY KEY,
     title    VARCHAR(64) NOT NULL,
     date     DATE NOT NULL,
     duration INT NOT NULL,
	 //ballet_School_id  INT NOT NULL REFERENCES balletSchool (id) ON DELETE CASCADE,
     dancers_ids INT NOT NULL REFERENCERS dancer(id)
     level    show_level NOT NULL
);

