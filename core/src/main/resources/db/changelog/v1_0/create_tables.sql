CREATE TABLE IF NOT EXISTS mind_well.users (
    id UUID PRIMARY KEY,
    username VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS mind_well.journal_entry (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL,
    mood_score INT NOT NULL,
    situation_text TEXT,
    thoughts_text TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT now(),
    modified_at TIMESTAMP NOT NULL DEFAULT now(),
    FOREIGN KEY (user_id) REFERENCES mind_well.users(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS mind_well.tag (
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    tag_type VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS mind_well.pattern (
    id UUID PRIMARY KEY,
    title VARCHAR(255) NOT NULL UNIQUE,
    description TEXT,
    keywords TEXT,
    pattern_type VARCHAR(50) NOT NULL,
    default_recommendation TEXT
);

CREATE TABLE IF NOT EXISTS mind_well.insight (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL,
    pattern_id UUID NOT NULL,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    recommendation TEXT,
    FOREIGN KEY (user_id) REFERENCES mind_well.users(id) ON DELETE CASCADE,
    FOREIGN KEY (pattern_id) REFERENCES mind_well.pattern(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS mind_well.entry_tags (
    entry_id UUID NOT NULL,
    tag_id UUID NOT NULL,
    PRIMARY KEY (entry_id, tag_id),
    FOREIGN KEY (entry_id) REFERENCES mind_well.journal_entry(id) ON DELETE CASCADE,
    FOREIGN KEY (tag_id) REFERENCES mind_well.tag(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS mind_well.insight_examples (
    insight_id UUID NOT NULL,
    entry_id UUID NOT NULL,
    PRIMARY KEY (insight_id, entry_id),
    FOREIGN KEY (insight_id) REFERENCES mind_well.insight(id) ON DELETE CASCADE,
    FOREIGN KEY (entry_id) REFERENCES mind_well.journal_entry(id) ON DELETE CASCADE
);
