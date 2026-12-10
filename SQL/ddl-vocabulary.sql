-- Active: 1796649868040@@127.0.0.1@55433@learndrdb-test
TRUNCATE TABLE words, users, roles RESTART IDENTITY CASCADE;
DROP SCHEMA if EXISTS public CASCADE;
CREATE SCHEMA if NOT EXISTS public;
SET search_path TO public;
CREATE EXTENSION IF NOT EXISTS citext;

-- roles
CREATE TABLE IF NOT EXISTS roles (
    "idRole" integer GENERATED ALWAYS AS IDENTITY (INCREMENT BY 1) PRIMARY KEY,
    code     text NOT NULL, -- name for backend
    name     text NOT NULL  -- readable, for UI
);

-- users
CREATE TABLE IF NOT EXISTS users (
    "idUser"          integer GENERATED ALWAYS AS IDENTITY (INCREMENT BY 1) PRIMARY KEY,
    "userName"        text NOT NULL,
    email             citext NOT NULL,
    "preferredLocale" char(2) NOT NULL,
    "passwordHash"    text NOT NULL,
    "emailVerifiedAt" timestamptz,
    "lastLoginAt"     timestamptz,
    "fkRoleId"        integer NOT NULL,

    CONSTRAINT "uxUsersEmail" UNIQUE (email),
    -- 2 буквы (ISO 639-1), в нижнем регистре
    CONSTRAINT "chkUsersPreferredLocale"
        CHECK ("preferredLocale" ~ '^[a-z]{2}$'),

    CONSTRAINT "fkUsersRoles"
        FOREIGN KEY ("fkRoleId")
        REFERENCES roles ("idRole")
);

-- words
CREATE TABLE IF NOT EXISTS words (
    "idWord"                  BIGINT GENERATED ALWAYS AS IDENTITY (INCREMENT BY 1) PRIMARY KEY,
    word                      TEXT NOT NULL,
    meaning                   TEXT NOT NULL,
    context                   TEXT,
    "learnProgressPercentage" INTEGER NOT NULL DEFAULT 0,
    "isLearned"               BOOLEAN NOT NULL DEFAULT FALSE,
    "createdAt"               timestamptz NOT NULL DEFAULT NOW(),
    "nextReviewAt"            timestamptz DEFAULT NOW() + INTERVAL '8 hours', -- repetition training field
    "repetitionCount"         INTEGER DEFAULT 0, -- count of successful repetition phases
    "reviewLapseCount"        INTEGER NOT NULL DEFAULT 0, -- count of failed reviews in repetition phase
    "fkUserId"                INTEGER NOT NULL,
    CONSTRAINT "wordProgressPercent" CHECK (
        (NOT "isLearned") OR ("learnProgressPercentage" = 100)
    ),
    CONSTRAINT "fkWordsUsers" FOREIGN KEY ("fkUserId") REFERENCES users ("idUser")
);
