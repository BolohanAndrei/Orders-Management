Orders Management Application
<br>

📌 Problem Statement
Managing client orders, products, and clients for a warehouse using traditional, hand-written registries is a time-consuming and inefficient process. This project provides a digital solution to streamline these operations by using a robust, database-driven application.

<br>

🎯 Main Objective
The main objective of this application is to design and implement a comprehensive system for managing client orders, products, and client data for a warehouse.

<br>

🔍 Sub-Objectives
Analyze the problem to identify and define key functional and non-functional requirements.

Design the application following a layered architecture pattern to ensure a clear separation of concerns.

Implement the application using Java, with a focus on database interaction and a user-friendly graphical interface.

Utilize reflection techniques to create generic and dynamic methods for database access and GUI generation.

Test the application to ensure all functionalities work correctly and data integrity is maintained.

<br>

🚀 Features
Layered Architecture: The application is structured into four distinct packages: dataAccessLayer, businessLayer, model, and presentation.

Database Integration: The system uses a relational database (e.g., MySQL) to store and manage data for products, clients, and orders.

Dynamic GUI Generation: Reflection is used to create a generic method that builds a table header and populates a table with data from any given list of objects, making the UI highly adaptable.

Generic Database Access: A generic class is implemented using reflection to dynamically generate database queries for CRUD (Create, Read, Update, Delete) operations on tables.

Order Processing: The application handles client orders, checks for sufficient product stock, and decrements stock upon finalization of an order.

Immutable Bill Records: The system defines an immutable Bill class using Java records to store order details, which can be inserted and read from a dedicated Log table.

Efficient Data Handling: The application uses lambda expressions and streams for efficient list and array processing.

<br>

🛠️ Technologies Used
Java: The core programming language.

Relational Database: The application is designed to work with a relational database like MySQL for data persistence.

JDBC (Java Database Connectivity): Used for connecting to and interacting with the database.

Java Reflection: A key technology used for creating dynamic database queries and generating UI components.

Java Records: Utilized to define the immutable Bill class.

Java Streams & Lambda Expressions: Employed for efficient data processing.

<br>

📖 Getting Started
Clone the repository:

git clone https://github.com/BolohanAndrei/Orders-Management.git

Set up the database:

Use the provided SQL dump file to create the necessary database and tables in your MySQL instance.

Ensure the database connection details in the application are correctly configured.

Compile and run the application: You will need a Java Development Kit (JDK) installed to build and run the project.

<br>

📌 Contribution
Contributions are welcome! Feel free to fork this repository and submit pull requests.
