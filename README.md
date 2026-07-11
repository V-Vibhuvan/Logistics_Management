# Logistics Management System

A modular, console-based Logistics Management System developed in Java that streamlines logistics operations through customer, driver, package, route, and delivery management. The application follows a layered architecture with JDBC-based data persistence, MySQL integration, and a native C++ module for route optimization.

---

## Overview

The Logistics Management System is designed to simulate the day-to-day operations of a logistics company through an interactive command-line interface. The project emphasizes clean software architecture by separating business logic, data access, and domain models into independent layers, making the codebase easier to maintain and extend.

The application also includes background services for automated system tasks and integrates with an external C++ implementation of Dijkstra's algorithm for shortest-path route calculation.

---

## Key Features

* **Customer Management**

  * Create, update, view, and delete customer records.

* **Driver Management**

  * Maintain driver information and assignments.

* **Package Management**

  * Register, update, and track packages throughout the delivery process.

* **Route Management**

  * Manage logistics routes used during deliveries.

* **Delivery Management**

  * Monitor and manage package deliveries.

* **JDBC-Based Database Persistence**

  * Perform database operations through repository classes using JDBC.

* **Background Processing**

  * Automatic data persistence
  * Delivery tracking
  * Daily summary generation

* **Route Optimization**

  * Executes an external C++ implementation of Dijkstra's algorithm using Java's `ProcessBuilder`.

---

# System Architecture

The application follows a layered architecture that separates presentation, business logic, and data access.

```text
                 Console Interface
                        │
                        ▼
                 Service Layer
                        │
                        ▼
             Repository Interfaces
                        │
                        ▼
         JDBC SQL Repository Layer
                        │
                        ▼
                  MySQL Database
```

Route optimization is handled independently by invoking a native executable.

```text
Java Application
       │
       ▼
ProcessBuilder
       │
       ▼
 dijkstra.exe (C++)
```

---

# Project Structure

```text
Logistics_Management-main/
│
├── src/
│   ├── db/
│   ├── Exceptions/
│   ├── interfaces/
│   ├── models/
│   ├── repositories/
│   │   └── sql/
│   ├── services/
│   ├── threading/
│   ├── utils/
│   ├── Main.java
│   └── Test.java
│
├── dijkstra.cpp
├── dijkstra.exe
├── delivery-log.txt
└── README.md
```

---

# Technology Stack

| Category              | Technology                        |
| --------------------- | --------------------------------- |
| Programming Language  | Java                              |
| Database              | MySQL                             |
| Database Connectivity | JDBC (Java Database Connectivity) |
| Native Module         | C++                               |
| Concurrency           | Java Threads                      |

---

# Core Components

## Domain Models

The application defines dedicated domain models representing the core entities of the logistics system.

* Person
* Customer
* Driver
* PackageItem
* Delivery
* Route
* RouteResult

Supporting enumerations include:

* DeliveryStatus
* PackageStatus

---

## Service Layer

Business logic is encapsulated within dedicated service classes.

* CustomerService
* DriverService
* PackageService
* RouteService
* DeliveryService
* DailyReportService
* ExportService

This separation allows application logic to remain independent from the underlying database implementation.

---

## Repository Layer

The project follows the **Repository Pattern** for database operations.

Repository interfaces define the contract for data access, while SQL repository implementations provide the concrete JDBC-based implementation.

Available SQL repositories include:

* CustomerSQLRepository
* DriverSQLRepository
* PackageSQLRepository
* RouteSQLRepository
* DeliverySQLRepository

This design improves maintainability by isolating SQL queries from the business logic.

---

## JDBC Integration

Database communication is implemented using **JDBC (Java Database Connectivity)**.

A dedicated database utility class manages database connections, while repository classes execute SQL operations using JDBC APIs. This abstraction enables the service layer to interact with persistent data without directly managing SQL statements or database connections.

The application communicates with a MySQL database named:

```text
logistics
```

Before running the project:

* Configure the JDBC connection URL.
* Update the database username and password if required.
* Add the MySQL JDBC Connector to the project's classpath.

---

## Background Services

The application initializes multiple background worker threads to automate recurring tasks.

* AutoSaveThread
* DeliveryTrackerThread
* DailySummaryThread

These services operate alongside the main application to improve system automation.

---

## Native Route Optimization

The project integrates a native C++ module for shortest-path computation.

Java invokes the executable using `ProcessBuilder`, allowing the application to leverage the performance of a compiled implementation of Dijkstra's algorithm.

Files included:

* `dijkstra.cpp`
* `dijkstra.exe`

Ensure the executable is available before running route-related functionality.

---

# Getting Started

## Prerequisites

* Java Development Kit (JDK)
* MySQL Server
* MySQL JDBC Connector
* C++ executable (`dijkstra.exe`)

---

## Installation

Clone the repository.

```bash
git clone <repository-url>
```

Configure the MySQL database connection.

Add the MySQL JDBC Connector to the project.

Build the project.
```

Run the application.
```

---

# Application Entry Point

The application starts from:

```text
src/Main.java
```

At startup, background services are initialized before presenting the interactive console menu for managing logistics operations.

---

# Design Principles

The project incorporates several software engineering principles:

* Layered Architecture
* Repository Pattern
* Separation of Concerns
* Object-Oriented Design
* Modular Code Organization
* JDBC-Based Persistence

These design choices make the application easier to maintain, extend, and test.

---

# Future Enhancements

Potential improvements include:

* REST API integration
* Graphical user interface
* Authentication and role-based authorization
* External configuration using properties files
* Logging framework integration
* Unit and integration testing
```
