CREATE TABLE IF NOT EXISTS notes (
    id       TEXT PRIMARY KEY,
    title    TEXT NOT NULL,
    details  TEXT NOT NULL 
);

CREATE TABLE IF NOT EXISTS folders (
    id           TEXT PRIMARY KEY,
    folder_name  TEXT NOT NULL,
    note_id      TEXT REFERENCES notes(id) ON DELETE SET NULL,
    parent_id    TEXT REFERENCES folders(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS files (
    id          TEXT PRIMARY KEY,
    title       TEXT NOT NULL,
    folder_id   TEXT NOT NULL REFERENCES folders(id) ON DELETE CASCADE,
    note_id     TEXT REFERENCES notes(id) ON DELETE SET NULL,
    copy_path   TEXT NOT NULL,
    sha256_hash TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS users (
    id              TEXT PRIMARY KEY,
    user_name       TEXT NOT NULL,
    password_hash   TEXT NOT NULL,
    hash_salt       TEXT NOT NULL
);