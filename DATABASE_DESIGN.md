# Database Design - Healthy Recipe Platform

## Entity Relationship Diagram (ER Diagram)

```
┌─────────────────┐       ┌─────────────────┐       ┌─────────────────┐
│      USERS      │       │     RECIPES     │       │     RATINGS     │
├─────────────────┤       ├─────────────────┤       ├─────────────────┤
│ id (PK)         │       │ id (PK)         │       │ id (PK)         │
│ username        │       │ title           │       │ rating          │
│ email           │       │ description     │       │ review          │
│ password        │       │ prep_time       │       │ user_id (FK)    │
│ first_name      │       │ cook_time       │       │ recipe_id (FK)  │
│ last_name       │       │ servings        │       │ created_at      │
│ role            │       │ difficulty      │       │ updated_at      │
│ created_at      │       │ calories        │       └─────────────────┘
│ updated_at      │       │ protein         │              │
└─────────────────┘       │ carbs           │              │
         │                │ fat             │              │
         │                │ fiber           │              │
         │                │ image_url       │              │
         │                │ author_id (FK)  │              │
         │                │ created_at      │              │
         │                │ updated_at      │              │
         │                └─────────────────┘              │
         │                         │                       │
         │                         │                       │
         └─────────────────────────┼───────────────────────┘
                                   │
         ┌─────────────────────────┼─────────────────────────┐
         │                         │                         │
         ▼                         ▼                         ▼
┌─────────────────┐       ┌─────────────────┐       ┌─────────────────┐
│    FAVORITES    │       │ COOKING_HISTORY │       │ RECIPE_CATEGORIES│
├─────────────────┤       ├─────────────────┤       ├─────────────────┤
│ id (PK)         │       │ id (PK)         │       │ recipe_id (FK)  │
│ user_id (FK)    │       │ user_id (FK)    │       │ categories      │
│ recipe_id (FK)  │       │ recipe_id (FK)  │       └─────────────────┘
│ created_at      │       │ cooked_at       │
└─────────────────┘       │ notes           │       ┌─────────────────┐
                          └─────────────────┘       │RECIPE_INGREDIENTS│
                                                    ├─────────────────┤
┌─────────────────┐       ┌─────────────────┐       │ recipe_id (FK)  │
│USER_DIETARY_PREF│       │ USER_ALLERGIES  │       │ ingredients     │
├─────────────────┤       ├─────────────────┤       └─────────────────┘
│ user_id (FK)    │       │ user_id (FK)    │
│ dietary_prefs   │       │ allergies       │       ┌─────────────────┐
└─────────────────┘       └─────────────────┘       │RECIPE_INSTRUCTIONS│
                                                    ├─────────────────┤
                                                    │ recipe_id (FK)  │
                                                    │ instructions    │
                                                    │ instruction_order│
                                                    └─────────────────┘
```

## Database Tables

### 1. USERS Table
```sql
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    role ENUM('USER', 'CHEF', 'ADMIN') DEFAULT 'USER',
    fitness_goal ENUM('WEIGHT_LOSS', 'MUSCLE_GAIN', 'MAINTENANCE', 'ENDURANCE'),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

### 2. RECIPES Table
```sql
CREATE TABLE recipes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    description TEXT NOT NULL,
    prep_time INT NOT NULL,
    cook_time INT NOT NULL,
    servings INT NOT NULL,
    difficulty ENUM('EASY', 'MEDIUM', 'HARD'),
    calories INT,
    protein DOUBLE,
    carbs DOUBLE,
    fat DOUBLE,
    fiber DOUBLE,
    image_url VARCHAR(500),
    author_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (author_id) REFERENCES users(id) ON DELETE CASCADE
);
```

### 3. RATINGS Table
```sql
CREATE TABLE ratings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    rating INT NOT NULL CHECK (rating >= 1 AND rating <= 5),
    review TEXT,
    user_id BIGINT NOT NULL,
    recipe_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (recipe_id) REFERENCES recipes(id) ON DELETE CASCADE,
    UNIQUE KEY unique_user_recipe (user_id, recipe_id)
);
```

### 4. FAVORITES Table
```sql
CREATE TABLE favorites (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    recipe_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (recipe_id) REFERENCES recipes(id) ON DELETE CASCADE,
    UNIQUE KEY unique_user_recipe_favorite (user_id, recipe_id)
);
```

### 5. COOKING_HISTORY Table
```sql
CREATE TABLE cooking_history (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    recipe_id BIGINT NOT NULL,
    cooked_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    notes TEXT,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (recipe_id) REFERENCES recipes(id) ON DELETE CASCADE
);
```

### 6. Supporting Tables for Collections

#### USER_DIETARY_PREFERENCES
```sql
CREATE TABLE user_dietary_preferences (
    user_id BIGINT NOT NULL,
    dietary_preferences ENUM('VEGETARIAN', 'VEGAN', 'GLUTEN_FREE', 'KETO', 'PALEO', 'LOW_CARB', 'HIGH_PROTEIN'),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
```

#### USER_ALLERGIES
```sql
CREATE TABLE user_allergies (
    user_id BIGINT NOT NULL,
    allergies VARCHAR(100),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
```

#### RECIPE_CATEGORIES
```sql
CREATE TABLE recipe_categories (
    recipe_id BIGINT NOT NULL,
    categories ENUM('BREAKFAST', 'LUNCH', 'DINNER', 'SNACK', 'DESSERT', 'APPETIZER', 'SOUP', 'SALAD', 'MAIN_COURSE', 'SIDE_DISH'),
    FOREIGN KEY (recipe_id) REFERENCES recipes(id) ON DELETE CASCADE
);
```

#### RECIPE_INGREDIENTS
```sql
CREATE TABLE recipe_ingredients (
    recipe_id BIGINT NOT NULL,
    ingredients TEXT,
    FOREIGN KEY (recipe_id) REFERENCES recipes(id) ON DELETE CASCADE
);
```

#### RECIPE_INSTRUCTIONS
```sql
CREATE TABLE recipe_instructions (
    recipe_id BIGINT NOT NULL,
    instructions TEXT,
    instruction_order INT,
    FOREIGN KEY (recipe_id) REFERENCES recipes(id) ON DELETE CASCADE
);
```

## Relationships

1. **Users to Recipes**: One-to-Many (One user can create many recipes)
2. **Users to Ratings**: One-to-Many (One user can rate many recipes)
3. **Recipes to Ratings**: One-to-Many (One recipe can have many ratings)
4. **Users to Favorites**: One-to-Many (One user can favorite many recipes)
5. **Recipes to Favorites**: One-to-Many (One recipe can be favorited by many users)
6. **Users to Cooking History**: One-to-Many (One user can have many cooking records)
7. **Recipes to Cooking History**: One-to-Many (One recipe can be cooked many times)

## Indexes for Performance

```sql
-- Performance indexes
CREATE INDEX idx_recipes_author ON recipes(author_id);
CREATE INDEX idx_recipes_calories ON recipes(calories);
CREATE INDEX idx_recipes_created_at ON recipes(created_at);
CREATE INDEX idx_ratings_recipe ON ratings(recipe_id);
CREATE INDEX idx_ratings_user ON ratings(user_id);
CREATE INDEX idx_favorites_user ON favorites(user_id);
CREATE INDEX idx_favorites_recipe ON favorites(recipe_id);
CREATE INDEX idx_cooking_history_user ON cooking_history(user_id);
CREATE INDEX idx_cooking_history_cooked_at ON cooking_history(cooked_at);
```

## Data Integrity Constraints

1. **Unique Constraints**: Username and email must be unique
2. **Rating Constraints**: Rating values must be between 1 and 5
3. **Foreign Key Constraints**: Maintain referential integrity
4. **Cascade Deletes**: When a user is deleted, their recipes, ratings, and favorites are also deleted
5. **Unique User-Recipe Pairs**: A user can only rate or favorite a recipe once