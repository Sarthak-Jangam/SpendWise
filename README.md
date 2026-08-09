SpendWise - Full-Stack Expense Tracker

SpendWise is a full-stack web application for managing personal expenses. Users can securely register, log in, add expenses, view their expenses, and delete them.

<img width="1920" height="1080" alt="Screenshot (19)" src="https://github.com/user-attachments/assets/0e181641-b902-4780-a211-77cb8c144ca4" />
<img width="1920" height="1080" alt="Screenshot (20)" src="https://github.com/user-attachments/assets/2f1dce4f-bfec-4254-82a2-2336c3459f7e" />

Features
User registration and login
JWT-based authentication
Secure user-specific expense data
Add, view, and delete expenses
React-based responsive interface
Real-time UI updates
RESTful backend API
MySQL database
Service and repository based backend architecture
Technology Stack
Backend
Java 17
Spring Boot
Spring Security
JWT
Spring Data JPA
Hibernate
MySQL
Maven
Frontend
React.js
Vite
JavaScript (ES6+)
React Router
Axios
CSS3
Node.js and npm
Project Structure
SpendWise/
├── spendwise-backend/
│   └── src/
│       └── main/
│           ├── java/
│           └── resources/
│
└── spendwise-frontend/
    ├── src/
    ├── public/
    └── package.json
Prerequisites

Before running the project, make sure you have:

Git
Java JDK 17 or later
Node.js and npm
MySQL
Installation
1. Clone the repository
git clone https://github.com/Sarthak-Jangam/SpendWise.git
cd SpendWise
2. Set up the Backend

Navigate to the backend directory:

cd spendwise-backend

Open:

src/main/resources/application.properties

Update the MySQL configuration:

spring.datasource.url=jdbc:mysql://localhost:3306/spendwise
spring.datasource.username=your_username
spring.datasource.password=your_password

Set your JWT secret key:

application.security.jwt.secret-key=your_secret_key

Start the Spring Boot application using your IDE or Maven.

3. Set up the Frontend

Open a new terminal and navigate to the frontend directory:

cd spendwise-frontend

Install the dependencies:

npm install

Create a .env file in the frontend root directory:

VITE_API_URL=http://localhost:8080/api

Start the development server:

npm run dev
Running the Application

After starting both applications:

Backend: http://localhost:8080
Frontend: http://localhost:5173

Open the frontend URL in your browser to use SpendWise.

API Endpoints
Method	Endpoint	            Description
POST	  /api/auth/register	Register a new user
POST	  /api/auth/login	    Login and receive a JWT
POST	  /api/expenses	      Create a new expense
GET	    /api/expenses	      Get expenses for the logged-in user
DELETE  /api/expenses/{id}	Delete an expense

Expense endpoints require authentication.

Authentication

SpendWise uses Spring Security and JSON Web Tokens (JWT) for authentication.

After a successful login, the user receives a JWT. The token is used to authenticate requests to protected expense endpoints.

Each user's expenses are associated with their account, ensuring that users can only access their own expense data.

Database

SpendWise uses MySQL for data storage.

