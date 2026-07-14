-- Create Database
CREATE DATABASE CovidDB;
USE CovidDB;

-- Create Countries Reference Table
CREATE TABLE countries (
    Country VARCHAR(50) PRIMARY KEY,
    Population BIGINT NOT NULL
);

-- Insert Countries
INSERT INTO countries VALUES
('India',1380004385),
('USA',331002651),
('UK',67886011);

-- Create COVID Cases Table
CREATE TABLE covid_cases (
    Country VARCHAR(50) NOT NULL,
    Date DATE NOT NULL,
    Confirmed_Cases INT NOT NULL,
    Deaths INT,
    Recoveries INT DEFAULT 0,
    Population BIGINT,
    Last_Updated TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    -- Composite Primary Key
    PRIMARY KEY (Country, Date),

    -- Foreign Key
    FOREIGN KEY (Country) REFERENCES countries(Country),

    -- Check Constraint
    CHECK (Deaths <= Confirmed_Cases),

    -- Unique Constraint
    UNIQUE (Country, Date)
);

-- Insert Sample Data
INSERT INTO covid_cases
(Country, Date, Confirmed_Cases, Deaths, Recoveries, Population)
VALUES
('India','2021-01-01',10300000,149000,9900000,1380004385),
('India','2021-02-01',10700000,154000,10300000,1380004385),
('USA','2021-01-01',20000000,346000,11800000,331002651),
('USA','2021-02-01',26000000,438000,16000000,331002651),
('UK','2021-01-01',2500000,74000,1700000,67886011),
('UK','2021-02-01',3800000,106000,2500000,67886011);

-- Display Data
SELECT * FROM countries;
SELECT * FROM covid_cases;