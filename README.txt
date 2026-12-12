JAVA PRACTICALS - LECTURES 32 TO 54
====================================

PROJECT TYPE
------------
Eclipse Maven Java project
Java version: 17
Database for JDBC practicals: Microsoft SQL Server (SSMS), NOT MySQL.

WHAT IS INCLUDED
----------------
Lecture 32-33: ProducerConsumer.java
Lecture 34-36: JDBCConnection.java and DbConfig.java
Lecture 37-39: StatementDemo.java
Lecture 40-42: CRUDDemo.java
Lecture 43-44: LambdaDemo.java
Lecture 45-46: StreamDemo.java
Lecture 47-48: GenericsDemo.java
Lecture 49-51: FileHandlingDemo.java
Lecture 52-54: FileCollectionIntegration.java

IMPORTANT: ONE-TIME SETUP
-------------------------
1. Extract this ZIP folder.
2. Open Eclipse.
3. Select File > Import.
4. Select Maven > Existing Maven Projects > Next.
5. Browse to the extracted folder "Java_Practicals_Lectures_32_54".
6. Select the pom.xml and click Finish.
7. Wait for Maven to download the Microsoft SQL Server JDBC driver.

SQL SERVER SETUP
----------------
1. Open Microsoft SQL Server Management Studio (SSMS).
2. Open sql/setup.sql from this project.
3. Execute the complete script in SSMS.
   (The GO batch separators are valid in SSMS.)
4. Confirm that CollegeDB and dbo.Student exist.

PASSWORD: EDIT ONLY ONE PLACE
-----------------------------
Open:
src/main/java/practicals/DbConfig.java

Replace:
PUT_YOUR_SQL_SERVER_PASSWORD_HERE

with your SQL Server password.

The project is configured for:
Server: localhost
Port: 1433
Database: CollegeDB
Login: sa

If your SQL Server uses a different server/instance, port, or login,
the connection settings in DbConfig.java will also need to be adjusted.
If you use Windows Authentication instead of SQL Server Authentication,
this sample's username/password connection will need a different setup.

HOW TO RUN EACH PRACTICAL
-------------------------
In Eclipse, expand:
src/main/java > practicals

Right-click the required class > Run As > Java Application.

Run classes separately. Suggested order:
1. ProducerConsumer
2. JDBCConnection
3. StatementDemo
4. CRUDDemo
5. LambdaDemo
6. StreamDemo
7. GenericsDemo
8. FileHandlingDemo
9. FileCollectionIntegration

NOTES
-----
- The JDBC classes use the shared DbConfig.java connection settings.
- StatementDemo and CRUDDemo use sample IDs and are designed to avoid
  duplicate-key errors on repeated runs.
- File practicals create their output files in the project's working
  directory (usually the project root).
- The SQL Server JDBC driver is fetched by Maven from the configured
  dependency in pom.xml; it is not copied into this ZIP.
- Use Git to commit the extracted project folder. Do not commit your
  real database password to a public repository. For a public Git repo,
  remove your password before pushing or move it to a local-only config.
