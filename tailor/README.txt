TAILORING ORDER AND FITTING PLANNER
Menu-driven Java application using JDBC and MySQL

ABOUT
A console application that manages a tailoring business: customers,
measurements, orders, fitting appointments, payments and reports.
Data is stored permanently in a MySQL database named TailoringPlanner.

FEATURES (menu options)
1.  Add Customer
2.  View Customers
3.  Add/Update Measurements
4.  Create Tailoring Order (garment category, quantity, alterations,
    delivery date, automatic charges)
5.  View Orders (with paid amount and balance)
6.  Update Order Status
    (Measurements Taken, Cutting, Stitching, Fitting, Ready for Delivery)
7.  Book Fitting Appointment (overlapping slots of the same tailor are rejected)
8.  Add Payment
9.  Pending Orders Report
10. Upcoming Appointments Report
11. Monthly Revenue Report

TECHNOLOGIES
Java, JDBC, MySQL, OOP, ArrayList, HashMap, Comparator, Stream API,
Date/Time API

REQUIREMENTS
- JDK 17 or higher
- MySQL Server and MySQL Workbench
- MySQL Connector/J (included in the lib folder)

SETUP
1. Open schema.sql in MySQL Workbench and run it.
   WARNING: it drops and recreates the TailoringPlanner database.
2. Open a terminal in this folder.
3. Set your MySQL password (it is not stored in the code):
   $env:DB_PASSWORD="your_password"

COMPILE
javac -cp ".;lib\mysql-connector-j-26.10.0.jar" -d out *.java

RUN
java -cp "out;lib\mysql-connector-j-26.10.0.jar" Main

FILES
Main.java                 Menu and program flow
DBConnection.java         JDBC connection to MySQL
InputHelper.java          Input reading and validation
CustomerManager.java      Options 1, 2
MeasurementManager.java   Option 3
OrderManager.java         Options 4, 5, 6
AppointmentManager.java   Option 7
PaymentManager.java       Option 8
ReportManager.java        Options 9, 10, 11
OrderRow.java             Order data holder
schema.sql                Database and tables

AUTHOR
Jashanpreet Kaur