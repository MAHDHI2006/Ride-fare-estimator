
Ride Fare Estimator - Spring Boot project
========================================

How to run:
1. Install MySQL and create a database named `ride_fare_db` or update application.properties.
2. Update `spring.datasource.username` and `spring.datasource.password` in src/main/resources/application.properties
3. Build and run with Maven:
   mvn clean package
   mvn spring-boot:run
4. Open http://localhost:8080/home

Features added (beyond your list):
- Ride history saved to DB
- Booking fee, surge multiplier support
- Simple modern Thymeleaf templates and CSS
- No Spring Security (simple session-based login as requested)
- Basic input validation via HTML attributes

Notes:
- Passwords are stored in plaintext intentionally because you requested no hashing. For any production use, DO NOT store plaintext passwords.
