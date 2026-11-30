TAILORING ORDER AND FITTING PLANNER
Menu-driven Java + MySQL (JDBC) application

Setup:
1. Run schema.sql in MySQL Workbench.
   WARNING: it drops and recreates the TailoringPlanner database.
2. Open a terminal in this folder and set your MySQL password:
   $env:DB_PASSWORD="your_password"
3. Compile:
   javac -cp ".;lib\mysql-connector-j-26.10.0.jar" -d out *.java
4. Run:
   java -cp "out;lib\mysql-connector-j-26.10.0.jar" Main