/*
Run this script in Microsoft SQL Server Management Studio (SSMS).
It creates CollegeDB and Student table if they do not already exist.
It also inserts the initial sample rows only when their IDs are absent.
*/

IF DB_ID('CollegeDB') IS NULL
BEGIN
    CREATE DATABASE CollegeDB;
END;
GO

USE CollegeDB;
GO

IF OBJECT_ID('dbo.Student', 'U') IS NULL
BEGIN
    CREATE TABLE dbo.Student (
        id INT PRIMARY KEY,
        name VARCHAR(50) NOT NULL,
        age INT NOT NULL
    );
END;
GO

IF NOT EXISTS (SELECT 1 FROM dbo.Student WHERE id = 101)
    INSERT INTO dbo.Student (id, name, age) VALUES (101, 'Rahul', 20);

IF NOT EXISTS (SELECT 1 FROM dbo.Student WHERE id = 102)
    INSERT INTO dbo.Student (id, name, age) VALUES (102, 'Priya', 21);

IF NOT EXISTS (SELECT 1 FROM dbo.Student WHERE id = 103)
    INSERT INTO dbo.Student (id, name, age) VALUES (103, 'Aman', 19);
GO

SELECT id, name, age FROM dbo.Student ORDER BY id;
GO
