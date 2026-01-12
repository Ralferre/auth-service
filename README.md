This project was built for study and portfolio purposes, building real prototypes and following real-world
backend security practices.

# Auth Service - Spring Security and JWT

# Project Description
This project implements an authentication and authorization service using Spring Security and JWT (JSON Web Tokens).
It is designed to be used by different applications as a centralized auth service, providing token-based 
authentication with expiration control.

The application defines two user profiles:

* ADMIN – has privileged access to manage the application and access protected routes.
* BASIC – has restricted access, limited to actions related to its own usage and reports.

The project uses its own database to store users and their associated roles.
To run the application locally, it is necessary to configure environment variables (listed in ENV.sample), including:

* Database URL, username, and password
* RSA private and public key files used for JWT signing and validation

# Future Improvements
Planned enhancements for future versions include:
* refresh token implementation;
* login rate limiting;
* observability and reporting (metrics and logs);
* microservices integration;
* swagger / openAPI documentation;

# Running the Auth Service
To start the application, follow the steps below:
1. navigate to the directory: auth-service/docker
2. start the PostgresSQL database container: docker compose up
3. after the database container is running, start the Java application configured with Sprin Security and JWT
authentication.

# Environment Variables
For security reasons, sensitive data is not hardcoded.
All required environment variables are described in the ENV.sample file and must be configured before running 
the application.

# Available Endpoints
The following endpoints were implemented to apply authentication and authorization concepts:
* POST /login - authenticates the user and returns an access token;
* POST /user - creates a new user in the application;
* GET /users - list all registered users (ADMIN only can access);
