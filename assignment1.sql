-- Create Database
CREATE DATABASE CovidDB;
USE CovidDB;

-- Disable Safe Update Mode
SET SQL_SAFE_UPDATES = 0;

-- Create covid_cases Table
CREATE TABLE covid_cases (
    Country VARCHAR(50),
    Date DATE,
    Confirmed_Cases INT,
    Deaths INT,
    Recoveries INT,
    Population BIGINT,
    PRIMARY KEY (Country, Date)
);

-- Create covid_deaths Table
CREATE TABLE covid_deaths (
    Country VARCHAR(50),
    Date DATE,
    Deaths INT,
    Death_Rate DECIMAL(5,2),
    PRIMARY KEY (Country, Date)
);

-- Create covid_vaccines Table
CREATE TABLE covid_vaccines (
    Country VARCHAR(50),
    Date DATE,
    Vaccinated BIGINT,
    Fully_Vaccinated BIGINT,
    Booster_Doses BIGINT,
    PRIMARY KEY (Country, Date)
);

-- Insert Sample Data
INSERT INTO covid_cases
(Country, Date, Confirmed_Cases, Deaths, Recoveries, Population)
VALUES
('India', '2021-01-01', 10300000, 149000, 9900000, 1380004385),
('India', '2021-02-01', 10700000, 154000, 10300000, 1380004385),
('USA', '2021-01-01', 20000000, 346000, 11800000, 331002651),
('USA', '2021-02-01', 26000000, 438000, 16000000, 331002651),
('UK', '2021-01-01', 2500000, 74000, 1700000, 67886011),
('UK', '2021-02-01', 3800000, 106000, 2500000, 67886011);

-- Update Case Information
UPDATE covid_cases
SET Confirmed_Cases = 10850000
WHERE Country = 'India'
AND Date = '2021-02-01';

-- Delete Incorrect Record
DELETE FROM covid_cases
WHERE Country = 'IN';

-- Delete Duplicate Record (Example)
DELETE FROM covid_cases
WHERE Country = 'India'
AND Date = '2021-01-01';

-- Add Vaccination Rate Column
ALTER TABLE covid_cases
ADD vaccination_rate DECIMAL(5,2);

-- Update Vaccination Rate
UPDATE covid_cases
SET vaccination_rate = 68.50
WHERE Country = 'India';

-- Re-enable Safe Update Mode
SET SQL_SAFE_UPDATES = 1;

-- Display Data
SELECT * FROM covid_cases;
SELECT * FROM covid_deaths;
SELECT * FROM covid_vaccines;