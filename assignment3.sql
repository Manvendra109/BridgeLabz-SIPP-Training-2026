-- Create Database
CREATE DATABASE CovidDB;
USE CovidDB;

-- Countries Table
CREATE TABLE countries (
    Country VARCHAR(50) PRIMARY KEY,
    Continent VARCHAR(50),
    Population BIGINT
);

INSERT INTO countries VALUES
('India','Asia',1380004385),
('USA','North America',331002651),
('UK','Europe',67886011);

-- COVID Cases Table
CREATE TABLE covid_cases (
    Country VARCHAR(50),
    Date DATE,
    Confirmed_Cases INT,
    Deaths INT,
    Recoveries INT,
    PRIMARY KEY (Country, Date),
    FOREIGN KEY (Country) REFERENCES countries(Country)
);

INSERT INTO covid_cases VALUES
('India','2021-01-01',10300000,149000,9900000),
('India','2021-02-01',10700000,154000,10300000),
('USA','2021-01-01',20000000,346000,11800000),
('USA','2021-02-01',26000000,438000,16000000),
('UK','2021-01-01',2500000,74000,1700000),
('UK','2021-02-01',3800000,106000,2500000);

-- COVID Deaths Table
CREATE TABLE covid_deaths (
    Country VARCHAR(50),
    Date DATE,
    Deaths INT
);

INSERT INTO covid_deaths VALUES
('India','2021-02-01',154000),
('USA','2021-02-01',438000),
('UK','2021-02-01',106000);

-- COVID Vaccines Table
CREATE TABLE covid_vaccines (
    Country VARCHAR(50),
    Date DATE,
    Vaccinated BIGINT
);

INSERT INTO covid_vaccines VALUES
('India','2021-02-01',120000000),
('USA','2021-02-01',90000000);
-- UK intentionally omitted to demonstrate LEFT JOIN

-------------------------------------------------------
-- Use Case 1: Highest Confirmed Cases (INNER JOIN)
-------------------------------------------------------
SELECT c.Country, cc.Date, cc.Confirmed_Cases
FROM covid_cases cc
INNER JOIN countries c
ON cc.Country = c.Country
WHERE cc.Date = '2021-02-01'
ORDER BY cc.Confirmed_Cases DESC
LIMIT 1;

-------------------------------------------------------
-- Use Case 2: Deaths and Vaccination Status (LEFT JOIN)
-------------------------------------------------------
SELECT d.Country, d.Date, d.Deaths, v.Vaccinated
FROM covid_deaths d
LEFT JOIN covid_vaccines v
ON d.Country = v.Country
AND d.Date = v.Date;

-------------------------------------------------------
-- Use Case 3: Total Deaths by Continent
-------------------------------------------------------
SELECT c.Continent,
SUM(cc.Deaths) AS Total_Deaths
FROM covid_cases cc
INNER JOIN countries c
ON cc.Country = c.Country
GROUP BY c.Continent;

-------------------------------------------------------
-- Use Case 4: Average Daily Deaths
-------------------------------------------------------
SELECT Date,
AVG(Deaths) AS Average_Deaths
FROM covid_cases
GROUP BY Date
ORDER BY Date;

-------------------------------------------------------
-- Use Case 5: Highest Infection Rate
-------------------------------------------------------
SELECT cc.Country,
cc.Confirmed_Cases,
c.Population,
(cc.Confirmed_Cases * 100.0 / c.Population) AS Infection_Rate
FROM covid_cases cc
INNER JOIN countries c
ON cc.Country = c.Country
ORDER BY Infection_Rate DESC;

-------------------------------------------------------
-- Display Tables
-------------------------------------------------------
SELECT * FROM countries;
SELECT * FROM covid_cases;
SELECT * FROM covid_deaths;
SELECT * FROM covid_vaccines;