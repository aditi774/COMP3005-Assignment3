Name: Aditi Lad
Student ID: 101299523
Course: COMP3005
Assignment #3 (Q1)

----- README FILE -----

OBJECTIVE:
This assignment is a application that implements a PostgreSQL database using the provided schema and write an
application in your language of choice that connects to this database to perform specific CRUD
(Create, Read, Update, Delete) operations.

STRUCTURE:
(a) Main.java - Jave source code for the application
(b) school.sql - PostgreSQL database creation script
(c) README.txt - setup and run instructions

SET-UP INSTRUCTIONS
1. Open pgAdmin and create a new database with the following command: CREATE DATABASE school;
2. Run the SQL script to create and insert data: psql -U [username] -d school -f school.sql
3. Make sure in the following Main.java file, your JDBC connections are correct.
4. Compile the Main.java file with the following command: javac Main.java
5. Run the java file with the following command: java Main

REQUIREMENTS:
Java - 17 or higher
PostgreSQL - 18
pgAdmin - 4+

VIDEO DEMONSTRATION:
https://youtu.be/CMWgBvqxzoI
