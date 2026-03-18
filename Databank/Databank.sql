-- BaghChal database schema
-- Run this once in your PostgreSQL database "baghchal"

CREATE TABLE players (
    player_id   INT          PRIMARY KEY,
    player_name VARCHAR(100) NOT NULL
);

CREATE TABLE games (
    game_id          INT         PRIMARY KEY,
    player_id        INT         NOT NULL REFERENCES players(player_id),
    winner           VARCHAR(10) NOT NULL,
    player_role      VARCHAR(10) NOT NULL,
    total_moves      INT         NOT NULL,
    duration_seconds INT         NOT NULL
);
