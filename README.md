# Pet Manager

REST API for pet management built with Spring Boot and Java 17.

## Tech Stack

- Java 17+
- Spring Boot 3.2.4
- Spring Web
- Spring Validation
- JUnit 5 + Mockito

## Getting Started

### Prerequisites
- JDK 17 or higher
- Maven 3.x

### Run the application
Open the project in IntelliJ and run `PetManagerApplication.java`, 
or from the terminal:
```bash
mvn spring-boot:run
```

The application starts on **http://localhost:8080**.

#### Troubleshooting
If the application fails to start with a `No qualifying bean` error, 
explicitly set the active profile in the Run Configuration under 
**Active profiles**:
```properties
spring.profiles.active=relational
```

This is already set in `application.properties`, but some IDE versions 
may not pick it up automatically.

### Sample data
On startup, the `DataInitializer` class automatically loads 3 sample pets:

| Name  | Species | Age | Owner       |
|-------|---------|-----|-------------|
| Fido  | Dog     | 3   | Mario Rossi |
| Micio | Cat     | 5   | Paolo Verdi |
| Bugs  | Rabbit  | 1   | -           |

## API Endpoints

| Method   | Endpoint          | Description        |
|----------|-------------------|--------------------|
| `GET`    | `/api/pets`       | Get all pets       |
| `GET`    | `/api/pets/{id}`  | Get pet by id      |
| `POST`   | `/api/pets`       | Create a new pet   |
| `PUT`    | `/api/pets/{id}`  | Update a pet       |
| `DELETE` | `/api/pets/{id}`  | Delete a pet       |

### Example request body (POST / PUT)
```json
{
  "name": "Rex",
  "species": "Dog",
  "age": 2,
  "ownerName": "Mario Rossi"
}
```

## Running the tests

From IntelliJ, right-click on `src/test` and select **Run All Tests**, 
or from the terminal:
```bash
mvn test
```

## Notes

- Data is stored **in memory** and resets on every restart.
