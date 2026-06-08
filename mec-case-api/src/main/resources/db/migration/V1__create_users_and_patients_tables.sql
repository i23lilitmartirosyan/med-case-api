CREATE TABLE users (
                       id BIGINT IDENTITY(1,1) PRIMARY KEY,
                       username NVARCHAR(255) NOT NULL UNIQUE,
                       password NVARCHAR(255) NOT NULL,
                       role NVARCHAR(50) NOT NULL
);

CREATE TABLE patient (
                         id BIGINT IDENTITY(1,1) PRIMARY KEY,
                         first_name NVARCHAR(255),
                         last_name NVARCHAR(255),
                         age INT NOT NULL
);