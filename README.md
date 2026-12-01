# Device Registry API

A REST API built using Java 21 and Spring Boot to manage devices

The application uses MySQL for data storage and Flyway for database migrations


## Requirements

- Java 21
- Maven
- MySQL 8.0

## Database Configuration

Create a MySQL database named:

`device_registry_api`

Set the following environment variables before running the application:

- `DB_URL=jdbc:mysql://localhost:3306/device_registry_api`
- `DB_USERNAME=root`
- `DB_PASSWORD=your_mysql_password`

Replace `your_mysql_password` with your MySQL password


## Running the Application

1. Clone the repository
2. Configure the database environment variables
3. Run the application using IntelliJ IDEA or Maven

The API will run at:

`http://localhost:8080`

Health check:

`http://localhost:8080/actuator/health`


Run the application using Maven:

```bash
mvn spring-boot:run
```



## API Endpoints

| Method | Endpoint | Description | Success Status |
|---|---|---|---|
| POST | `/api/devices` | Add a new device | 201 Created |
| GET | `/api/devices` | Retrieve all devices | 200 OK |
| GET | `/api/devices/{id}` | Retrieve a device by ID | 200 OK |

### Example POST Request

URL: `POST http://localhost:8080/api/devices`

Request Body:

```json
{
  "deviceId": "CAM-001",
  "deviceName": "Gate Camera",
  "deviceType": "CAMERA"
}
```


### Example GET Requests

Retrieve all devices:

`GET http://localhost:8080/api/devices`

Retrieve a device by ID:

`GET http://localhost:8080/api/devices/CAM-001`


### Error Responses

- `400 Bad Request`: Required fields are blank or invalid
- `404 Not Found`: Device ID does not exist
- `409 Conflict`: Device ID already exists
-Example duplicate ID response:

```text
409 Conflict

Device ID already exists
```

The integration tests use a separate MySQL test database:

`device_registry_api_test`

Test database configuration is provided in `src/test/resources/application-test.properties`



## Testing

The project includes:

- Service unit tests
- API integration tests

Tests were executed successfully using Maven:

```bash
mvn test
```

Test Results:

- Tests run: 3
- Failures: 0
- Errors: 0
- Skipped: 0

## Postman Collection

The Postman collection is available in the `postman` folder

It contains 6 API requests for testing device operations and error responses

## Data Persistence

Device data was successfully tested after restarting the application

A device was created, the application was stopped and restarted, and the device was retrieved successfully


