🚍 Bus Ticket Booking System

A console-based Java project built using JDBC and MySQL that simulates a real-world Bus Ticket Booking System.
This project is part of my 10 Projects in 10 Days challenge (Day 8).

✨ Features

🔴 Book a Seat – Reserve a seat dynamically.

🔴 View Reservation – Check all booked seats with passenger details.

🔴 Edit Reservation – Update passenger details easily.

🔴 Print Ticket – Generate a ticket with all booking information.

🔴 Exit – Securely close the application.

🛠️ Tech Stack

Java (Core + JDBC) – For application logic

MySQL – For data storage & management

📌 Project Highlights

Implements CRUD operations (Create, Read, Update, Delete) using JDBC.

Demonstrates Java + Database integration in a structured way.

Focus on modular coding, data consistency, and console interaction.

Acts as a foundation project before moving towards Hibernate & Spring Boot.

🗄️ Database Setup

Run the following MySQL queries to set up the database:

CREATE DATABASE bus_booking;

USE bus_booking;

CREATE TABLE reservations (
    id INT AUTO_INCREMENT PRIMARY KEY,
    passenger_name VARCHAR(100) NOT NULL,
    seat_number INT NOT NULL UNIQUE,
    journey_date DATE NOT NULL
);

▶️ How to Run

Clone this repository:

git clone https://github.com/vedantzape/bus-ticket-booking-system.git


Import into your IDE (IntelliJ / Eclipse).

Configure MySQL connection in your DBConnection.java.

Run the Main.java file.

🔮 Next Steps

I am now moving from JDBC → Hibernate to build more advanced and scalable Java projects.
Stay tuned for upcoming Hibernate + Spring Boot projects 🚀

🤝 Connect with Me
www.linkedin.com/in/vedantzape30

📌 LinkedIn

📌 GitHub
