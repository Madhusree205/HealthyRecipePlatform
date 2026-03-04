# Healthy Recipe Recommendation and Rating Platform

A comprehensive web-based platform that helps users discover healthy recipes tailored to their dietary preferences and health goals. Built with Spring Boot, MySQL, and Thymeleaf.

## 🎯 Project Overview

This platform provides a complete solution for recipe management, personalized recommendations, and community-driven ratings. Users can upload recipes, get AI-powered recommendations based on their preferences, and track their cooking journey.

## ✨ Features

### Core Functionality
- **User Authentication & Authorization** - Secure JWT-based authentication with role management
- **Recipe Management** - Create, read, update, delete recipes with rich nutrition information
- **Smart Recommendations** - AI-powered recipe suggestions based on user preferences and behavior
- **Rating & Review System** - Community-driven feedback with 5-star ratings and reviews
- **Favorites & Tracking** - Save favorite recipes and track cooking history
- **Advanced Search** - Filter recipes by ingredients, nutrition, difficulty, and categories

### User Roles
- **Regular Users** - Browse, rate, and favorite recipes
- **Chefs** - All user capabilities plus recipe creation and management
- **Admins** - Full system access including user and content moderation

### Technical Features
- **Responsive Web Design** - Bootstrap-based UI that works on all devices
- **REST API** - Complete RESTful API for mobile app integration
- **Data Validation** - Comprehensive input validation and error handling
- **Security** - Password encryption, JWT tokens, and role-based access control

## 🛠️ Technology Stack

### Backend
- **Spring Boot 3.2.0** - Main application framework
- **Spring Security** - Authentication and authorization
- **Spring Data JPA** - Database abstraction layer
- **MySQL 8.0** - Primary database
- **JWT** - Token-based authentication
- **Maven** - Dependency management

### Frontend
- **Thymeleaf** - Server-side templating engine
- **Bootstrap 5** - CSS framework
- **Font Awesome** - Icons
- **JavaScript** - Client-side interactions

### Development Tools
- **Java 17** - Programming language
- **Hibernate** - ORM framework
- **BCrypt** - Password hashing

## 📋 Prerequisites

Before running this application, make sure you have:

- **Java 17** or higher
- **Maven 3.6+**
- **MySQL 8.0+**
- **Git**

## 🚀 Installation & Setup

### 1. Clone the Repository
```bash
git clone https://github.com/yourusername/healthy-recipe-platform.git
cd healthy-recipe-platform
```

### 2. Database Setup
```sql
-- Create database
CREATE DATABASE healthy_recipe_db;

-- Create user (optional)
CREATE USER 'recipe_user'@'localhost' IDENTIFIED BY 'password';
GRANT ALL PRIVILEGES ON healthy_recipe_db.* TO 'recipe_user'@'localhost';
FLUSH PRIVILEGES;
```

### 3. Configure Application Properties
Update `src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/healthy_recipe_db
    username: root  # or recipe_user
    password: your_password
```

### 4. Build and Run
```bash
# Build the application
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## 📚 API Documentation

### Authentication Endpoints
```
POST /api/auth/register - Register new user
POST /api/auth/login    - User login
```

### Recipe Endpoints
```
GET    /api/recipes           - Get all recipes (paginated)
GET    /api/recipes/{id}      - Get recipe by ID
POST   /api/recipes           - Create new recipe (authenticated)
PUT    /api/recipes/{id}      - Update recipe (authenticated)
DELETE /api/recipes/{id}      - Delete recipe (authenticated)
```

### Recommendation Endpoints
```
GET /api/recommendations/personalized - Get personalized recommendations
GET /api/recommendations/category/{category} - Get by category
GET /api/recommendations/healthy - Get healthy options
```

### Rating Endpoints
```
GET    /api/ratings/recipe/{recipeId} - Get recipe ratings
POST   /api/ratings                  - Add/update rating
DELETE /api/ratings/{id}             - Delete rating
```

For complete API documentation, see [API_DOCUMENTATION.md](API_DOCUMENTATION.md)

## 🗄️ Database Schema

The application uses the following main entities:

- **Users** - User accounts with preferences and roles
- **Recipes** - Recipe information with nutrition data
- **Ratings** - User ratings and reviews
- **Favorites** - User's favorite recipes
- **Cooking History** - Track user's cooking activities

For detailed database design, see [DATABASE_DESIGN.md](DATABASE_DESIGN.md)

## 🏗️ Architecture

The application follows a layered architecture:

1. **Presentation Layer** - Thymeleaf templates and REST controllers
2. **Service Layer** - Business logic and recommendation algorithms
3. **Repository Layer** - Data access using Spring Data JPA
4. **Database Layer** - MySQL database with optimized schema

For detailed architecture diagrams, see [UML_DIAGRAMS.md](UML_DIAGRAMS.md)

## 🔧 Configuration

### JWT Configuration
```yaml
jwt:
  secret: your-secret-key
  expiration: 86400000  # 24 hours
```

### Database Configuration
```yaml
spring:
  jpa:
    hibernate:
      ddl-auto: update  # Use 'create' for first run
    show-sql: true
```

## 🧪 Testing

### Run Tests
```bash
mvn test
```

### Test Coverage
The application includes:
- Unit tests for services
- Integration tests for repositories
- Controller tests for API endpoints

## 📱 Usage Examples

### Register a New User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "johndoe",
    "email": "john@example.com",
    "password": "password123",
    "firstName": "John",
    "lastName": "Doe"
  }'
```

### Create a Recipe
```bash
curl -X POST http://localhost:8080/api/recipes \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "title": "Healthy Quinoa Bowl",
    "description": "Nutritious quinoa bowl with vegetables",
    "ingredients": ["1 cup quinoa", "2 cups broth"],
    "instructions": ["Cook quinoa", "Add vegetables"],
    "prepTime": 15,
    "cookTime": 20,
    "servings": 2,
    "calories": 350
  }'
```

## 🔒 Security Features

- **Password Encryption** - BCrypt hashing
- **JWT Authentication** - Stateless token-based auth
- **Role-based Access Control** - Different permissions for users/chefs/admins
- **Input Validation** - Comprehensive data validation
- **SQL Injection Prevention** - Parameterized queries via JPA

## 🚀 Deployment

### Production Deployment
1. Build the JAR file: `mvn clean package`
2. Set production environment variables
3. Deploy to your server
4. Configure reverse proxy (Nginx recommended)
5. Set up SSL/TLS certificates

### Docker Deployment (Optional)
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/healthy-recipe-platform-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👥 Team

- **Developer**: Your Name
- **Academic Year**: 2025-2026 (Odd Semester)
- **Project**: Semester End Project Examination

## 📞 Support

For support and questions:
- Create an issue on GitHub
- Email: support@healthyrecipeplatform.com

## 🔄 Version History

- **v1.0.0** - Initial release with core functionality
- **v1.1.0** - Added recommendation engine
- **v1.2.0** - Enhanced UI and mobile responsiveness

---

**Note**: This is an academic project developed for the Semester End Project Examination (Nov/Dec 2025). The platform demonstrates modern web development practices using Spring Boot, MySQL, and Thymeleaf.