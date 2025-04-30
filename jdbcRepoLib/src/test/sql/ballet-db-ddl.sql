-- Enum para DanceStyle
CREATE TYPE dance_style AS ENUM ('CLASSICAL', 'CONTEMPORARY', 'JAZZ', 'HIP_HOP', 'BALLET');

-- Enum para ShowLevel
CREATE TYPE show_level AS ENUM ('BEGINNER', 'INTERMEDIATE', 'ADVANCED', 'PROFESSIONAL');
-----------
-- Ballet school table
CREATE TABLE balletschools (
    id SERIAL PRIMARY KEY,
    name TEXT NOT NULL,
    location TEXT NOT NULL
);

-- Dancer table
CREATE TABLE dancers (
    id SERIAL PRIMARY KEY,
    name TEXT NOT NULL,
    age INT NOT NULL,
    role TEXT NOT NULL,
    experienceyears INT NOT NULL,
    ballet_school_id INT NOT NULL,
    style dance_style NOT NULL,
    FOREIGN KEY (ballet_school_id) REFERENCES balletschools(id) ON DELETE CASCADE
);

-- Show table
CREATE TABLE shows (
    id SERIAL PRIMARY KEY,
    title TEXT NOT NULL,
    date TEXT NOT NULL,
    duration INT NOT NULL,
    ballet_school_id INT NOT NULL,
    level show_level NOT NULL,
    FOREIGN KEY (ballet_school_id) REFERENCES balletschools(id) ON DELETE CASCADE
);