CREATE TABLE articles (
    id SERIAL,
    heading VARCHAR(100) NOT NULL UNIQUE,
    content TEXT NOT NULL,
    creator VARCHAR(50) NOT NULL,
    views INT NOT NULL DEFAULT 0,
    PRIMARY KEY(id)
);