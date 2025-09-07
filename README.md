# Spring Boot Middleware Application

This is a scalable, secure, and modular Spring Boot application designed to serve as a backend middleware for enterprise systems. It includes features like user authentication, role-based access control, RESTful APIs, and integration with external services.

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7.0-brightgreen)
![Java](https://img.shields.io/badge/Java-8+-blue)
![License](https://img.shields.io/badge/license-MIT-green)

## Features

- User authentication and role-based access control (RBAC)
- RESTful APIs for product management
- In-memory H2 database for development
- Sample data initialization
- Frontend test interface

## Prerequisites

- Java 8 or higher
- Maven 3.6 or higher

## Getting Started

1. Clone the repository:
   ```bash
   git clone https://github.com/eddyas400-hub/springbootmiddlewar.git
   ```
2. Navigate to the project directory:
   ```bash
   cd springbootmiddlewar
   ```
3. Build the project:
   ```bash
   mvn clean install
   ```
4. Run the application:
   ```bash
   mvn spring-boot:run
   ```
   Or:
   ```bash
   java -jar target/springboot-middleware-0.0.1-SNAPSHOT.jar
   ```

## Accessing the Application

- The application will start on `http://localhost:8080`
- H2 Console: `http://localhost:8080/h2-console`
  - JDBC URL: `jdbc:h2:mem:testdb`
  - Username: `sa`
  - Password: `password`

## API Endpoints

### Public Endpoints
- `POST /api/public/register` - Register a new user

### Product Endpoints
- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `POST /api/products` - Create a new product
- `PUT /api/products/{id}` - Update a product
- `DELETE /api/products/{id}` - Delete a product

### Authentication
- The application uses HTTP Basic Authentication
- Pre-created users:
  - Admin: username `admin`, password `admin123`
  - User: username `user`, password `user123`

## Testing with Frontend

Open `http://localhost:8080` in your browser to access the test interface.

## Database Schema

The application uses three main entities:

1. **Users** - Store user information
2. **Roles** - Define user roles (USER, ADMIN)
3. **Products** - Store product information

## Security

- Passwords are encrypted using BCrypt
- Role-based access control (RBAC) implementation
- CSRF protection disabled for testing purposes

## Built With

- Spring Boot 2.7.0
- Spring Security
- Spring Data JPA
- H2 Database
- Maven

## License

This project is licensed under the MIT License.

## Contributing

1. Fork it
2. Create your feature branch (`git checkout -b feature/fooBar`)
3. Commit your changes (`git commit -am 'Add some fooBar'`)
4. Push to the branch (`git push origin feature/fooBar`)
5. Create a new Pull Request

## Author

[eddyas400-hub](https://github.com/eddyas400-hub)