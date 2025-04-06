-- Enum for Permission
CREATE TYPE permission AS ENUM ('READ_ONLY', 'READ_WRITE');

-- Enum for ChannelType
CREATE TYPE channel_type AS ENUM ('PUBLIC', 'PRIVATE');

-- Enum para DanceStyle
CREATE TYPE dance_style AS ENUM ('CLASSICAL', 'CONTEMPORARY', 'JAZZ', 'HIP_HOP', 'BALLET');

-- Enum para ShowLevel
CREATE TYPE show_level AS ENUM ('BEGINNER', 'INTERMEDIATE', 'ADVANCED', 'PROFESSIONAL');

-- User table
CREATE TABLE users
(
    id        SERIAL PRIMARY KEY,
    name      VARCHAR(255)        NOT NULL,
    email     VARCHAR(255) UNIQUE NOT NULL,
    birthdate DATE                NOT NULL
);

-- Channel table
CREATE TABLE channels
(
    name                   VARCHAR(32) PRIMARY KEY,
    type                   channel_type NOT NULL,
    created_at             BIGINT       NOT NULL,
    is_archived            BOOLEAN      NOT NULL DEFAULT FALSE,
    max_message_length     INT          NOT NULL CHECK (max_message_length > 0),
    max_members            INT          NOT NULL CHECK (max_members > 0),
    is_read_only           BOOLEAN      NOT NULL DEFAULT FALSE,
    last_message_timestamp BIGINT
);

-- Message table
CREATE TABLE messages
(
    id           SERIAL PRIMARY KEY,
    content      TEXT        NOT NULL,
    timestamp    BIGINT      NOT NULL,
    user_id      INT         NOT NULL REFERENCES users (id) ON DELETE CASCADE,
    channel_name VARCHAR(32) NOT NULL REFERENCES channels (name) ON DELETE CASCADE
);

-- Member table
CREATE TABLE members
(
    id           SERIAL PRIMARY KEY,
    user_id      INT         NOT NULL REFERENCES users (id) ON DELETE CASCADE,
    channel_name VARCHAR(32) NOT NULL REFERENCES channels (name) ON DELETE CASCADE,
    permission   permission  NOT NULL,
    UNIQUE (user_id, channel_name) -- Ensures a user is a member only once per channel
);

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

-- Show table
CREATE TABLE show
(
     id       SERIAL PRIMARY KEY,
     title    VARCHAR(64) NOT NULL,
     date     DATE NOT NULL,
     duration INT NOT NULL,
     level    VARCHAR(64)
);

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




