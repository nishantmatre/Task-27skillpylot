# Book UI — Login and Access Control

A beginner-friendly Spring Boot project demonstrating a Thymeleaf login page and protection of `/books/**` with Spring Security.

## Requirements
- Java 17+
- Maven 3.6+
- Internet connection on first build (Maven downloads dependencies)

## Run in VS Code
1. Extract the ZIP.
2. Open the extracted `book-ui-login-security` folder in VS Code.
3. Install the **Extension Pack for Java** (if not already installed).
4. Open a terminal in the project folder and run:
   ```bash
   mvn spring-boot:run
   ```
5. Visit http://localhost:8080/login

## Demo credentials
- Username: `student`
- Password: `password123`

## Verify access control
1. Open `http://localhost:8080/books` in a private/incognito window while logged out.
2. Spring Security redirects you to the login page.
3. Sign in using the demo credentials.
4. Confirm the book collection appears.
5. Click Logout and retry `/books`; it should redirect to login.

The demo account is in-memory and hard-coded for learning purposes. Do not use this configuration for production.
