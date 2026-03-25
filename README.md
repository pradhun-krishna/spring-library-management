# Children Library Management System

A full-stack web application designed for managing a children's library. It features role-based access for Admins, Parents, and Members (Children), allowing for efficient book discovery, borrowing, and fine management.

## 🚀 Technologies Used

### Backend
- **Java 17**
- **Spring Boot 3.0.1** (REST API)
- **Spring Data JPA** (ORM)
- **Spring Security** (JWT Authentication)
- **MySQL 8** (Database)
- **Maven** (Dependency Management)

### Frontend
- **React 19**
- **TypeScript**
- **Material UI** (UI Component Library)
- **Axios** (HTTP Client)
- **React Router DOM** (Client-side Routing)

## ✨ Core Features
- **Role-Based Authentication**: Secure login and authorization using JWT for different user types (Admin, Parent, Member).
- **Book Management**: Admins can add, update, and remove books and manage different book categories.
- **Borrowing System**: Streamlined process for members to borrow books, and for admins/parents to track borrowed items.
- **Fine Tracking**: Automated tracking and management of fines for overdue library items.
- **User Management**: Admins can manage member and parent profiles securely.


## 📂 Project Structure

```text
springapp/
├── src/main/java.../springapp/   # Backend Source Code
│   ├── controller/               # REST API Controllers (Admin, Auth, Book, etc.)
│   ├── model/                    # JPA Entities (AppUser, Book, Borrow, Fine, Member)
│   ├── repository/               # Data Access Layer
│   ├── service/                  # Business Logic Layer
│   └── security/                 # JWT & Spring Security Config
├── src/main/resources/           # Backend Config (application.properties)
├── pom.xml                       # Maven Dependencies
└── frontend/                     # React Frontend Source Code
    ├── src/                      # UI Components, Pages, and Hooks
    └── package.json              # NPM Dependencies
```

## 🛠️ Prerequisites

Make sure you have the following installed on your machine:
- **[Java 17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)**
- **[Maven](https://maven.apache.org/download.cgi)**
- **[MySQL](https://dev.mysql.com/downloads/mysql/)** Server (v8+)
- **[Node.js](https://nodejs.org/)** (v16+) & **npm**

## 🏁 Getting Started

### 1. Database Setup
1. Create a MySQL database named `appdb`.
2. Ensure you have the credentials properly set up for your local MySQL server.
3. Update the `spring.datasource.username` and `spring.datasource.password` in `springapp/src/main/resources/application.properties` to match your local database credentials if they differ from the defaults.

### 2. Running the Backend (Spring Boot)
1. Open up a terminal and navigate to the root directory `springapp/`.
2. Build the project using Maven:
   ```bash
   mvn clean install
   ```
3. Run the Spring Boot application:
   ```bash
   mvn spring-boot:run
   ```
   > The backend API will start running on `http://localhost:8080`.

### 3. Running the Frontend (React)
1. Open a new terminal and navigate to the frontend directory:
   ```bash
   cd springapp/frontend
   ```
2. Install the required npm packages:
   ```bash
   npm install
   ```
3. Start the React development server:
   ```bash
   npm start
   ```
   > The frontend will typically be accessible at `http://localhost:3000`.

## 📜 API Endpoints Overview

The backend exposes several REST API resources:
- `/api/auth/` - Authentication & Registration (Login, Signup)
- `/api/admin/` - Administrative functions (User tracking globally)
- `/api/books/` - Book Retrieval, Creation, Updating
- `/api/categories/` - Book Category management
- `/api/borrows/` - Managing borrowing lifecycles
- `/api/fines/` - Tracking member fines
- `/api/members/` / `/api/parents/` - Persona-specific endpoints

*(Note: Most endpoints require a valid Bearer JWT token in the `Authorization` header)*
