# City Guide Application

A Java console application that helps users find restaurants in a city, with details like location, menu, pricing and ratings.

## Features
- List all restaurants
- Search by cuisine or location
- Filter by maximum cost for two / minimum rating
- Sort by rating
- View a restaurant's menu
- Add new restaurants and menu items

## Requirements
- JDK 17 or higher

## Run
```bash
mkdir -p out
javac -d out src/main/java/com/cityguide/*.java
java -cp out com.cityguide.Main
```

## Project Structure
```
src/main/java/com/cityguide/
  Main.java                  # console UI
  Restaurant.java            # restaurant model
  MenuItem.java              # menu item model
  RestaurantRepository.java  # in-memory data + search/filter logic
```

## Future Improvements
- Database (MySQL/PostgreSQL) with JDBC
- REST API with Spring Boot
- User reviews and login
