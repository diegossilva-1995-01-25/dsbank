-- Database: dsbank

DROP DATABASE IF EXISTS dsbank;

CREATE DATABASE dsbank
    WITH 
    OWNER = postgres
    ENCODING = 'UTF8'
    LC_COLLATE = 'Portuguese_Brazil.1252'
    LC_CTYPE = 'Portuguese_Brazil.1252'
    TABLESPACE = pg_default
    CONNECTION LIMIT = -1;
    
CREATE TABLE public."usuario"
(
    nome character varying(50) NOT NULL,
    login character varying(50) NOT NULL,
    documento bigint NOT NULL,
    senha character varying(256) NOT NULL,
    PRIMARY KEY (login)
);

ALTER TABLE public."usuario"
    OWNER to postgres;