# UML Diagrams - Healthy Recipe Platform

## 1. System Architecture Diagram

```
┌─────────────────────────────────────────────────────────────────┐
│                    PRESENTATION LAYER                           │
├─────────────────────────────────────────────────────────────────┤
│  Web Interface (Thymeleaf)  │  REST API (JSON)  │  Mobile App   │
│  - Login/Register Pages     │  - Authentication  │  - Future     │
│  - Recipe CRUD Forms        │  - Recipe CRUD     │  - Extension  │
│  - Dashboard                │  - Recommendations │               │
│  - Search & Browse          │  - Ratings/Reviews │               │
└─────────────────────────────────────────────────────────────────┘
                                    │
                                    ▼
┌─────────────────────────────────────────────────────────────────┐
│                    CONTROLLER LAYER                             │
├─────────────────────────────────────────────────────────────────┤
│  AuthController  │  RecipeController  │  RatingController       │
│  - login()       │  - createRecipe()  │  - addRating()          │
│  - register()    │  - updateRecipe()  │  - getRatings()         │
│  - logout()      │  - deleteRecipe()  │  - deleteRating()       │
│                  │  - searchRecipes() │                         │
├─────────────────────────────────────────────────────────────────┤
│  RecommendationController  │  FavoriteController                │
│  - getPersonalized()       │  - addFavorite()                   │
│  - getByCategory()         │  - removeFavorite()                │
│  - getHealthy()            │  - getUserFavorites()              │
└─────────────────────────────────────────────────────────────────┘
                                    │
                                    ▼
┌─────────────────────────────────────────────────────────────────┐
│                    SERVICE LAYER                                │
├─────────────────────────────────────────────────────────────────┤
│  UserService           │  RecipeService        │  RatingService │
│  - registerUser()      │  - createRecipe()     │  - addRating() │
│  - authenticateUser()  │  - updateRecipe()     │  - getRatings()│
│  - updateProfile()     │  - deleteRecipe()     │  - calcAverage()│
│                        │  - searchRecipes()    │                │
├─────────────────────────────────────────────────────────────────┤
│  RecommendationService │  FavoriteService      │  SecurityService│
│  - getPersonalized()   │  - addToFavorites()   │  - generateJWT()│
│  - calculateScore()    │  - removeFromFav()    │  - validateJWT()│
│  - filterByPrefs()     │  - getUserFavorites() │  - encryptPass()│
└─────────────────────────────────────────────────────────────────┘
                                    │
                                    ▼
┌─────────────────────────────────────────────────────────────────┐
│                    REPOSITORY LAYER                             │
├─────────────────────────────────────────────────────────────────┤
│  UserRepository        │  RecipeRepository     │  RatingRepository│
│  - findByUsername()    │  - findByKeyword()    │  - findByRecipe()│
│  - findByEmail()       │  - findByCategory()   │  - findAvgRating()│
│  - save()              │  - findByCalories()   │  - save()        │
│                        │  - save()             │                  │
├─────────────────────────────────────────────────────────────────┤
│  FavoriteRepository    │  CookingHistoryRepo   │                  │
│  - findByUser()        │  - findByUser()       │                  │
│  - existsByUserRecipe()│  - findMostCooked()   │                  │
│  - save()              │  - save()             │                  │
└─────────────────────────────────────────────────────────────────┘
                                    │
                                    ▼
┌─────────────────────────────────────────────────────────────────┐
│                    DATA ACCESS LAYER                            │
├─────────────────────────────────────────────────────────────────┤
│                    Spring Data JPA / Hibernate                  │
│                         MySQL Database                          │
└─────────────────────────────────────────────────────────────────┘
```

## 2. Class Diagram

```
┌─────────────────────────┐
│         User            │
├─────────────────────────┤
│ - id: Long              │
│ - username: String      │
│ - email: String         │
│ - password: String      │
│ - firstName: String     │
│ - lastName: String      │
│ - role: Role            │
│ - dietaryPrefs: Set     │
│ - allergies: Set        │
│ - fitnessGoal: Goal     │
│ - createdAt: DateTime   │
├─────────────────────────┤
│ + getters/setters()     │
│ + preUpdate()           │
└─────────────────────────┘
            │ 1
            │ authors
            │ *
┌─────────────────────────┐
│        Recipe           │
├─────────────────────────┤
│ - id: Long              │
│ - title: String         │
│ - description: String   │
│ - ingredients: List     │
│ - instructions: List    │
│ - prepTime: Integer     │
│ - cookTime: Integer     │
│ - servings: Integer     │
│ - difficulty: Enum      │
│ - categories: Set       │
│ - calories: Integer     │
│ - protein: Double       │
│ - carbs: Double         │
│ - fat: Double           │
│ - fiber: Double         │
│ - imageUrl: String      │
│ - author: User          │
│ - createdAt: DateTime   │
├─────────────────────────┤
│ + getTotalTime()        │
│ + getters/setters()     │
│ + preUpdate()           │
└─────────────────────────┘
            │ 1
            │ rated by
            │ *
┌─────────────────────────┐
│        Rating           │
├─────────────────────────┤
│ - id: Long              │
│ - rating: Integer       │
│ - review: String        │
│ - user: User            │
│ - recipe: Recipe        │
│ - createdAt: DateTime   │
├─────────────────────────┤
│ + getters/setters()     │
│ + preUpdate()           │
└─────────────────────────┘

┌─────────────────────────┐
│       Favorite          │
├─────────────────────────┤
│ - id: Long              │
│ - user: User            │
│ - recipe: Recipe        │
│ - createdAt: DateTime   │
├─────────────────────────┤
│ + getters/setters()     │
└─────────────────────────┘

┌─────────────────────────┐
│    CookingHistory       │
├─────────────────────────┤
│ - id: Long              │
│ - user: User            │
│ - recipe: Recipe        │
│ - cookedAt: DateTime    │
│ - notes: String         │
├─────────────────────────┤
│ + getters/setters()     │
└─────────────────────────┘
```

## 3. Use Case Diagram

```
                    Healthy Recipe Platform Use Cases

    ┌─────────────┐
    │    User     │
    └─────────────┘
           │
           │ ┌─────────────────────────────────────────────────┐
           ├─│ Register Account                                │
           ├─│ Login/Logout                                    │
           ├─│ Browse Recipes                                  │
           ├─│ Search Recipes                                  │
           ├─│ View Recipe Details                             │
           ├─│ Rate & Review Recipes                           │
           ├─│ Add/Remove Favorites                            │
           ├─│ Get Personalized Recommendations                │
           ├─│ Track Cooking History                           │
           ├─│ Update Profile & Preferences                    │
           └─│ View Dashboard                                  │
             └─────────────────────────────────────────────────┘

    ┌─────────────┐
    │    Chef     │
    └─────────────┘
           │
           │ ┌─────────────────────────────────────────────────┐
           ├─│ All User Capabilities                           │
           ├─│ Create Recipes                                  │
           ├─│ Edit Own Recipes                                │
           ├─│ Delete Own Recipes                              │
           ├─│ Upload Recipe Images                            │
           ├─│ Categorize Recipes                              │
           └─│ Add Nutrition Information                       │
             └─────────────────────────────────────────────────┘

    ┌─────────────┐
    │   Admin     │
    └─────────────┘
           │
           │ ┌─────────────────────────────────────────────────┐
           ├─│ All Chef Capabilities                           │
           ├─│ Manage All Users                                │
           ├─│ Moderate Recipes                                │
           ├─│ Delete Any Recipe                               │
           ├─│ View System Analytics                           │
           └─│ Manage User Roles                               │
             └─────────────────────────────────────────────────┘

    ┌─────────────┐
    │   System    │
    └─────────────┘
           │
           │ ┌─────────────────────────────────────────────────┐
           ├─│ Generate Recommendations                        │
           ├─│ Calculate Recipe Scores                         │
           ├─│ Send Notifications                              │
           ├─│ Backup Data                                     │
           └─│ Generate Reports                                │
             └─────────────────────────────────────────────────┘
```

## 4. Sequence Diagram - Recipe Creation

```
User        Controller      Service         Repository      Database
 │              │              │               │              │
 │─────────────▶│              │               │              │
 │ POST /recipes│              │               │              │
 │              │─────────────▶│               │              │
 │              │ createRecipe()│               │              │
 │              │              │──────────────▶│              │
 │              │              │ validateUser()│              │
 │              │              │              │─────────────▶│
 │              │              │              │ SELECT user  │
 │              │              │              │◀─────────────│
 │              │              │◀──────────────│              │
 │              │              │               │              │
 │              │              │──────────────▶│              │
 │              │              │ save(recipe)  │              │
 │              │              │              │─────────────▶│
 │              │              │              │ INSERT recipe│
 │              │              │              │◀─────────────│
 │              │              │◀──────────────│              │
 │              │◀─────────────│               │              │
 │◀─────────────│              │               │              │
 │ 201 Created  │              │               │              │
```

## 5. Activity Diagram - Recipe Recommendation Process

```
                    Recipe Recommendation Process

    ┌─────────────┐
    │    Start    │
    └─────────────┘
           │
           ▼
    ┌─────────────┐
    │ Get User    │
    │ Preferences │
    └─────────────┘
           │
           ▼
    ┌─────────────┐
    │ Fetch All   │
    │ Recipes     │
    └─────────────┘
           │
           ▼
    ┌─────────────┐
    │ For Each    │
    │ Recipe      │
    └─────────────┘
           │
           ▼
    ┌─────────────┐      ┌─────────────┐
    │ Calculate   │ ────▶│ Check       │
    │ Base Score  │      │ Dietary     │
    └─────────────┘      │ Preferences │
           │             └─────────────┘
           ▼                    │
    ┌─────────────┐             ▼
    │ Check       │      ┌─────────────┐
    │ Fitness     │      │ Check       │
    │ Goals       │      │ Allergies   │
    └─────────────┘      └─────────────┘
           │                    │
           ▼                    ▼
    ┌─────────────┐      ┌─────────────┐
    │ Calculate   │      │ Apply       │
    │ Category    │ ────▶│ Popularity  │
    │ Similarity  │      │ Boost       │
    └─────────────┘      └─────────────┘
           │                    │
           ▼                    ▼
    ┌─────────────┐      ┌─────────────┐
    │ Aggregate   │      │ Sort by     │
    │ Final Score │ ────▶│ Score       │
    └─────────────┘      └─────────────┘
           │                    │
           ▼                    ▼
    ┌─────────────┐      ┌─────────────┐
    │ More        │ Yes  │ Return Top  │
    │ Recipes?    │ ────▶│ N Results   │
    └─────────────┘      └─────────────┘
           │ No                 │
           ▼                    ▼
    ┌─────────────┐      ┌─────────────┐
    │    End      │      │    End      │
    └─────────────┘      └─────────────┘
```

## 6. Component Diagram

```
┌─────────────────────────────────────────────────────────────────┐
│                    Healthy Recipe Platform                      │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│  ┌─────────────────┐    ┌─────────────────┐                    │
│  │  Web Interface  │    │   REST API      │                    │
│  │   Component     │    │   Component     │                    │
│  │                 │    │                 │                    │
│  │ - Thymeleaf     │    │ - JSON Endpoints│                    │
│  │ - Bootstrap     │    │ - JWT Auth      │                    │
│  │ - JavaScript    │    │ - CORS Support  │                    │
│  └─────────────────┘    └─────────────────┘                    │
│           │                       │                            │
│           └───────────┬───────────┘                            │
│                       │                                        │
│  ┌─────────────────────────────────────────────────────────┐   │
│  │              Security Component                         │   │
│  │                                                         │   │
│  │ - JWT Token Management                                  │   │
│  │ - Password Encryption                                   │   │
│  │ - Role-based Access Control                             │   │
│  │ - Authentication Filter                                 │   │
│  └─────────────────────────────────────────────────────────┘   │
│                       │                                        │
│  ┌─────────────────────────────────────────────────────────┐   │
│  │              Business Logic Component                   │   │
│  │                                                         │   │
│  │ ┌─────────────┐ ┌─────────────┐ ┌─────────────────┐    │   │
│  │ │    User     │ │   Recipe    │ │ Recommendation  │    │   │
│  │ │   Service   │ │   Service   │ │    Service      │    │   │
│  │ └─────────────┘ └─────────────┘ └─────────────────┘    │   │
│  │                                                         │   │
│  │ ┌─────────────┐ ┌─────────────┐ ┌─────────────────┐    │   │
│  │ │   Rating    │ │  Favorite   │ │   Validation    │    │   │
│  │ │   Service   │ │   Service   │ │    Service      │    │   │
│  │ └─────────────┘ └─────────────┘ └─────────────────┘    │   │
│  └─────────────────────────────────────────────────────────┘   │
│                       │                                        │
│  ┌─────────────────────────────────────────────────────────┐   │
│  │              Data Access Component                      │   │
│  │                                                         │   │
│  │ ┌─────────────┐ ┌─────────────┐ ┌─────────────────┐    │   │
│  │ │    User     │ │   Recipe    │ │     Rating      │    │   │
│  │ │ Repository  │ │ Repository  │ │   Repository    │    │   │
│  │ └─────────────┘ └─────────────┘ └─────────────────┘    │   │
│  │                                                         │   │
│  │ ┌─────────────┐ ┌─────────────┐                        │   │
│  │ │  Favorite   │ │   Cooking   │                        │   │
│  │ │ Repository  │ │   History   │                        │   │
│  │ └─────────────┘ │ Repository  │                        │   │
│  │                 └─────────────┘                        │   │
│  └─────────────────────────────────────────────────────────┘   │
│                       │                                        │
│  ┌─────────────────────────────────────────────────────────┐   │
│  │              Database Component                         │   │
│  │                                                         │   │
│  │                    MySQL Database                       │   │
│  │                                                         │   │
│  │ - User Tables                                           │   │
│  │ - Recipe Tables                                         │   │
│  │ - Rating Tables                                         │   │
│  │ - Relationship Tables                                   │   │
│  └─────────────────────────────────────────────────────────┘   │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
```

## 7. Deployment Diagram

```
┌─────────────────────────────────────────────────────────────────┐
│                      Production Environment                     │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│  ┌─────────────────┐    ┌─────────────────┐                    │
│  │  Load Balancer  │    │   Web Server    │                    │
│  │    (Nginx)      │────│    (Tomcat)     │                    │
│  │                 │    │                 │                    │
│  │ - SSL/TLS       │    │ - Spring Boot   │                    │
│  │ - Rate Limiting │    │ - Application   │                    │
│  │ - Caching       │    │ - Port 8080     │                    │
│  └─────────────────┘    └─────────────────┘                    │
│                                   │                            │
│                                   │                            │
│  ┌─────────────────┐    ┌─────────────────┐                    │
│  │   File Storage  │    │    Database     │                    │
│  │     (AWS S3)    │    │     Server      │                    │
│  │                 │    │    (MySQL)      │                    │
│  │ - Recipe Images │    │                 │                    │
│  │ - Static Assets │    │ - User Data     │                    │
│  │ - Backups       │    │ - Recipe Data   │                    │
│  └─────────────────┘    │ - Relationships │                    │
│                         │ - Port 3306     │                    │
│                         └─────────────────┘                    │
│                                                                 │
│  ┌─────────────────┐    ┌─────────────────┐                    │
│  │   Monitoring    │    │     Logging     │                    │
│  │   (Prometheus)  │    │   (ELK Stack)   │                    │
│  │                 │    │                 │                    │
│  │ - Metrics       │    │ - Application   │                    │
│  │ - Alerts        │    │   Logs          │                    │
│  │ - Health Checks │    │ - Error Tracking│                    │
│  └─────────────────┘    └─────────────────┘                    │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
```