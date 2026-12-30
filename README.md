Student Management System


Project Overview -
A Java-based Student Management System developed using java 17, JDBC and MySQL. It allows users to manage student records through a simple console-based menu.

Technologies used -
1. Java 17
2. MySQL
3. JDBC (MySQL Connector/J)
4. SQL
5. Notepad and CMD


Features -
1. Add Student
2. Display All Students
3. Search Student by ID
4. Update Student Details
5. Delete Student
6. Calculate Student Grade

Database Structure -
Database: student_db

Table: students

Column               Data Type
id                         INT (Primary Key)
name                   VARCHAR(100)
age                       INT
marks                  DOUBLE
grade                   VARCHAR(5)


How to run -
1.  Install Java 17 and MySQL server.
2. Create the student_db database and students table.
3. Download MySQL Connector/J.
4. Update the database password in DBConnection.java.
5. Complie the java files:
      javac -cp ".;mysql-connector-j-26.10.0.jar" Main.java Student.java DBConnection.java Student.java
      java -cp ".;mysql-connector-j-26.10.0.jar" Main


Database Connection -
The application connects to MySQL using JDBC and uses PreparedStatement for database operations.

Security: Do not publish your actual database password. Replace it with a placeholder before uploading the source code.