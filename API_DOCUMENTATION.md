# REST API Documentation - Healthy Recipe Platform

## Base URL
```
http://localhost:8080/api
```

## Authentication
All protected endpoints require JWT token in the Authorization header:
```
Authorization: Bearer <jwt_token>
```

## API Endpoints

### 1. Authentication Module

#### Register User
- **POST** `/auth/register`
- **Description**: Register a new user account
- **Request Body**:
```json
{
    "username": "johndoe",
    "email": "john@example.com",
    "password": "password123",
    "firstName": "John",
    "lastName": "Doe"
}
```
- **Response**:
```json
{
    "message": "User registered successfully!",
    "userId": 1
}
```

#### Login
- **POST** `/auth/login`
- **Description**: Authenticate user and get JWT token
- **Request Body**:
```json
{
    "usernameOrEmail": "johndoe",
    "password": "password123"
}
```
- **Response**:
```json
{
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "type": "Bearer"
}
```

### 2. Recipe Management Module

#### Get All Recipes
- **GET** `/recipes`
- **Description**: Get paginated list of recipes
- **Query Parameters**:
  - `page` (optional): Page number (default: 0)
  - `size` (optional): Page size (default: 10)
  - `search` (optional): Search keyword
- **Response**:
```json
{
    "content": [
        {
            "id": 1,
            "title": "Healthy Quinoa Bowl",
            "description": "Nutritious quinoa bowl with vegetables",
            "prepTime": 15,
            "cookTime": 20,
            "servings": 2,
            "difficulty": "EASY",
            "calories": 350,
            "protein": 12.5,
            "carbs": 45.0,
            "fat": 8.0,
            "fiber": 6.0,
            "author": {
                "id": 1,
                "username": "johndoe"
            },
            "createdAt": "2025-01-01T10:00:00"
        }
    ],
    "totalElements": 50,
    "totalPages": 5,
    "size": 10,
    "number": 0
}
```

#### Get Recipe by ID
- **GET** `/recipes/{id}`
- **Description**: Get detailed recipe information
- **Response**:
```json
{
    "id": 1,
    "title": "Healthy Quinoa Bowl",
    "description": "Nutritious quinoa bowl with vegetables",
    "ingredients": [
        "1 cup quinoa",
        "2 cups vegetable broth",
        "1 bell pepper, diced"
    ],
    "instructions": [
        "Rinse quinoa thoroughly",
        "Bring broth to boil",
        "Add quinoa and simmer for 15 minutes"
    ],
    "prepTime": 15,
    "cookTime": 20,
    "servings": 2,
    "difficulty": "EASY",
    "categories": ["LUNCH", "MAIN_COURSE"],
    "calories": 350,
    "protein": 12.5,
    "carbs": 45.0,
    "fat": 8.0,
    "fiber": 6.0,
    "imageUrl": "https://example.com/image.jpg",
    "author": {
        "id": 1,
        "username": "johndoe",
        "firstName": "John",
        "lastName": "Doe"
    },
    "createdAt": "2025-01-01T10:00:00",
    "updatedAt": "2025-01-01T10:00:00"
}
```

#### Create Recipe
- **POST** `/recipes` (Protected)
- **Description**: Create a new recipe
- **Request Body**:
```json
{
    "title": "Healthy Quinoa Bowl",
    "description": "Nutritious quinoa bowl with vegetables",
    "ingredients": [
        "1 cup quinoa",
        "2 cups vegetable broth",
        "1 bell pepper, diced"
    ],
    "instructions": [
        "Rinse quinoa thoroughly",
        "Bring broth to boil",
        "Add quinoa and simmer for 15 minutes"
    ],
    "prepTime": 15,
    "cookTime": 20,
    "servings": 2,
    "difficulty": "EASY",
    "categories": ["LUNCH", "MAIN_COURSE"],
    "calories": 350,
    "protein": 12.5,
    "carbs": 45.0,
    "fat": 8.0,
    "fiber": 6.0,
    "imageUrl": "https://example.com/image.jpg"
}
```

#### Update Recipe
- **PUT** `/recipes/{id}` (Protected)
- **Description**: Update existing recipe (only author or admin)
- **Request Body**: Same as create recipe

#### Delete Recipe
- **DELETE** `/recipes/{id}` (Protected)
- **Description**: Delete recipe (only author or admin)
- **Response**:
```json
{
    "message": "Recipe deleted successfully"
}
```

### 3. Rating & Review Module

#### Get Recipe Ratings
- **GET** `/ratings/recipe/{recipeId}`
- **Description**: Get all ratings for a specific recipe
- **Response**:
```json
{
    "averageRating": 4.2,
    "totalRatings": 15,
    "ratings": [
        {
            "id": 1,
            "rating": 5,
            "review": "Absolutely delicious and healthy!",
            "user": {
                "username": "foodlover"
            },
            "createdAt": "2025-01-01T12:00:00"
        }
    ]
}
```

#### Add/Update Rating
- **POST** `/ratings` (Protected)
- **Description**: Add or update rating for a recipe
- **Request Body**:
```json
{
    "recipeId": 1,
    "rating": 5,
    "review": "Absolutely delicious and healthy!"
}
```

#### Delete Rating
- **DELETE** `/ratings/{id}` (Protected)
- **Description**: Delete user's rating

### 4. Recommendation Module

#### Get Personalized Recommendations
- **GET** `/recommendations/personalized` (Protected)
- **Description**: Get personalized recipe recommendations
- **Query Parameters**:
  - `limit` (optional): Number of recommendations (default: 10)
- **Response**:
```json
{
    "recommendations": [
        {
            "id": 5,
            "title": "Mediterranean Salad",
            "description": "Fresh Mediterranean-style salad",
            "calories": 320,
            "matchScore": 8.5,
            "matchReasons": [
                "Matches your dietary preferences",
                "Aligns with your fitness goals"
            ]
        }
    ]
}
```

#### Get Recommendations by Category
- **GET** `/recommendations/category/{category}`
- **Description**: Get recommendations by recipe category
- **Parameters**:
  - `category`: BREAKFAST, LUNCH, DINNER, SNACK, etc.
  - `limit` (optional): Number of recommendations

#### Get Healthy Recommendations
- **GET** `/recommendations/healthy`
- **Description**: Get healthy recipe recommendations
- **Query Parameters**:
  - `maxCalories` (optional): Maximum calories per serving
  - `limit` (optional): Number of recommendations

### 5. Favorites Module

#### Get User Favorites
- **GET** `/favorites` (Protected)
- **Description**: Get user's favorite recipes
- **Response**:
```json
{
    "favorites": [
        {
            "id": 1,
            "recipe": {
                "id": 5,
                "title": "Quinoa Buddha Bowl",
                "calories": 350
            },
            "createdAt": "2025-01-01T15:00:00"
        }
    ]
}
```

#### Add to Favorites
- **POST** `/favorites` (Protected)
- **Description**: Add recipe to favorites
- **Request Body**:
```json
{
    "recipeId": 5
}
```

#### Remove from Favorites
- **DELETE** `/favorites/recipe/{recipeId}` (Protected)
- **Description**: Remove recipe from favorites

### 6. User Profile Module

#### Get User Profile
- **GET** `/users/profile` (Protected)
- **Description**: Get current user's profile
- **Response**:
```json
{
    "id": 1,
    "username": "johndoe",
    "email": "john@example.com",
    "firstName": "John",
    "lastName": "Doe",
    "role": "USER",
    "dietaryPreferences": ["VEGETARIAN", "LOW_CARB"],
    "allergies": ["nuts", "dairy"],
    "fitnessGoal": "WEIGHT_LOSS",
    "createdAt": "2025-01-01T08:00:00"
}
```

#### Update User Profile
- **PUT** `/users/profile` (Protected)
- **Description**: Update user profile
- **Request Body**:
```json
{
    "firstName": "John",
    "lastName": "Doe",
    "dietaryPreferences": ["VEGETARIAN", "LOW_CARB"],
    "allergies": ["nuts"],
    "fitnessGoal": "WEIGHT_LOSS"
}
```

## Error Responses

### Validation Error (400)
```json
{
    "error": "Validation failed",
    "details": {
        "title": "Title is required",
        "prepTime": "Prep time must be positive"
    }
}
```

### Unauthorized (401)
```json
{
    "error": "Unauthorized",
    "message": "JWT token is missing or invalid"
}
```

### Forbidden (403)
```json
{
    "error": "Forbidden",
    "message": "You don't have permission to access this resource"
}
```

### Not Found (404)
```json
{
    "error": "Not Found",
    "message": "Recipe not found"
}
```

### Internal Server Error (500)
```json
{
    "error": "Internal Server Error",
    "message": "An unexpected error occurred"
}
```

## Rate Limiting
- **Rate Limit**: 100 requests per minute per IP
- **Headers**:
  - `X-RateLimit-Limit`: Request limit
  - `X-RateLimit-Remaining`: Remaining requests
  - `X-RateLimit-Reset`: Reset time

## Data Validation Rules

### Recipe Validation
- Title: Required, max 200 characters
- Description: Required, max 1000 characters
- Prep Time: Required, positive integer
- Cook Time: Required, positive integer
- Servings: Required, positive integer
- Calories: Optional, positive integer
- Nutrition values: Optional, positive numbers

### User Validation
- Username: Required, 3-50 characters, unique
- Email: Required, valid email format, unique
- Password: Required, minimum 6 characters
- Names: Required, max 50 characters each

### Rating Validation
- Rating: Required, integer between 1-5
- Review: Optional, max 1000 characters