# Flight Management System - Complete Guide

## Project Overview

This is a comprehensive Airline Reservation System built with Spring Boot that provides complete flight management capabilities including flight creation, scheduling, rescheduling, and real-time status updates.

## System Architecture

### Core Components

1. **Models (Entities)**
   - `Flight`: Core flight information (ID, origin, destination, duration)
   - `FlightSchedule`: Flight scheduling details (dates, times, schedule ID)
   - `Airport`: Airport information (code, location, description, country)

2. **Services**
   - `FlightService`: Main business logic for flight operations
   - `FlightDataService`: External API integration for real-time flight data

3. **Controllers**
   - `FlightController`: REST API endpoints for flight management

4. **Repositories**
   - `FlightRepository`: Data access for Flight entities
   - `FlightScheduleRepository`: Data access for FlightSchedule entities
   - `AirportRepository`: Data access for Airport entities

## Database Schema

### Flight Table
```sql
CREATE TABLE flight (
    flight_ID VARCHAR(15) PRIMARY KEY,
    origin VARCHAR(10) REFERENCES airport(airport_code),
    destination VARCHAR(10) REFERENCES airport(airport_code),
    duration TIME
);
```

### Flight Schedule Table
```sql
CREATE TABLE flight_schedule (
    schedule_ID VARCHAR(15) PRIMARY KEY,
    flight_ID VARCHAR(15) REFERENCES flight(flight_ID),
    starting_time TIME,
    starting_date DATE,
    stopping_date DATE,
    stopping_time TIME
);
```

### Airport Table
```sql
CREATE TABLE airport (
    airport_code VARCHAR(10) PRIMARY KEY,
    location_ID VARCHAR(50),
    description VARCHAR(255),
    country VARCHAR(100)
);
```

## API Endpoints

### Base URL: `http://localhost:8080/api/flights`

### 1. Flight Creation and Management

#### Create New Flight
- **POST** `/create`
- **Description**: Creates a new flight with schedule
- **Request Body**:
```json
{
    "flightId": "AI101",
    "originAirportCode": "DEL",
    "destinationAirportCode": "BOM",
    "duration": "02:30:00",
    "scheduleId": "SCH001",
    "startingTime": "10:00:00",
    "startingDate": "2024-01-15",
    "stoppingDate": "2024-01-15",
    "stoppingTime": "12:30:00",
    "price": 299.99,
    "totalSeats": 180,
    "aircraftModel": "Boeing 737",
    "flightStatus": "Scheduled"
}
```

#### Get All Flights
- **GET** `/all`
- **Description**: Retrieves all flights in the system

#### Get Flight by ID
- **GET** `/{flightId}`
- **Description**: Retrieves a specific flight by its ID
- **Example**: `GET /api/flights/AI101`

#### Update Flight
- **PUT** `/{flightId}`
- **Description**: Updates an existing flight
- **Request Body**: Same as CreateFlightRequest

#### Delete Flight
- **DELETE** `/{flightId}`
- **Description**: Deletes a flight and all its schedules

### 2. Flight Scheduling and Rescheduling

#### Reschedule Flight
- **PUT** `/{scheduleId}/reschedule`
- **Description**: Reschedules a flight with new dates/times
- **Request Body**:
```json
{
    "scheduleId": "SCH001",
    "newStartingDate": "2024-01-16",
    "newStoppingDate": "2024-01-16",
    "newStartingTime": "11:00:00",
    "newStoppingTime": "13:30:00",
    "reason": "Weather conditions",
    "notificationMessage": "Flight AI101 has been rescheduled due to weather conditions"
}
```

### 3. Flight Search and Information

#### Search Flights
- **POST** `/search`
- **Description**: Search flights by origin, destination, and date
- **Request Body**:
```json
{
    "fromAirport": "DEL",
    "toAirport": "BOM",
    "bookingDate": "2024-01-15"
}
```

#### Search Flights by Date
- **GET** `/search/date/{bookingDate}`
- **Description**: Search flights by specific date
- **Example**: `GET /api/flights/search/date/2024-01-15`

#### Get Flight Details
- **GET** `/details/{scheduleId}`
- **Description**: Get comprehensive flight information including real-time status
- **Example**: `GET /api/flights/details/SCH001`

### 4. Flight Filtering

#### Get Flights by Origin
- **GET** `/origin/{airportCode}`
- **Description**: Get all flights departing from a specific airport
- **Example**: `GET /api/flights/origin/DEL`

#### Get Flights by Destination
- **GET** `/destination/{airportCode}`
- **Description**: Get all flights arriving at a specific airport
- **Example**: `GET /api/flights/destination/BOM`

#### Get Flights by Status
- **GET** `/status/{status}`
- **Description**: Get flights by their current status
- **Example**: `GET /api/flights/status/Scheduled`

## Postman Collection Examples

### 1. Create Airport (Prerequisite)
```json
POST http://localhost:8080/api/airports/create
{
    "airportCode": "DEL",
    "locationId": "DEL001",
    "description": "Indira Gandhi International Airport",
    "country": "India"
}
```

### 2. Create Flight
```json
POST http://localhost:8080/api/flights/create
{
    "flightId": "AI101",
    "originAirportCode": "DEL",
    "destinationAirportCode": "BOM",
    "duration": "02:30:00",
    "scheduleId": "SCH001",
    "startingTime": "10:00:00",
    "startingDate": "2024-01-15",
    "stoppingDate": "2024-01-15",
    "stoppingTime": "12:30:00",
    "price": 299.99,
    "totalSeats": 180,
    "aircraftModel": "Boeing 737",
    "flightStatus": "Scheduled"
}
```

### 3. Search Flights
```json
POST http://localhost:8080/api/flights/search
{
    "fromAirport": "DEL",
    "toAirport": "BOM",
    "bookingDate": "2024-01-15"
}
```

### 4. Reschedule Flight
```json
PUT http://localhost:8080/api/flights/SCH001/reschedule
{
    "scheduleId": "SCH001",
    "newStartingDate": "2024-01-16",
    "newStoppingDate": "2024-01-16",
    "newStartingTime": "11:00:00",
    "newStoppingTime": "13:30:00",
    "reason": "Weather conditions",
    "notificationMessage": "Flight AI101 has been rescheduled due to weather conditions"
}
```

## Field Descriptions

### Flight Fields
- **flightId**: Unique identifier for the flight (e.g., "AI101", "BA123")
- **originAirportCode**: IATA code of departure airport (e.g., "DEL", "LHR")
- **destinationAirportCode**: IATA code of arrival airport (e.g., "BOM", "JFK")
- **duration**: Flight duration in HH:MM:SS format
- **aircraftModel**: Type of aircraft (e.g., "Boeing 737", "Airbus A320")

### Schedule Fields
- **scheduleId**: Unique identifier for the schedule
- **startingTime**: Departure time in HH:MM:SS format
- **startingDate**: Departure date in YYYY-MM-DD format
- **stoppingTime**: Arrival time in HH:MM:SS format
- **stoppingDate**: Arrival date in YYYY-MM-DD format

### Airport Fields
- **airportCode**: IATA 3-letter airport code (e.g., "DEL", "BOM")
- **locationId**: Internal location identifier
- **description**: Airport name and location
- **country**: Country where airport is located

## Real-time Features

### Flight Status Updates
The system integrates with external flight APIs to provide:
- Real-time flight status (Scheduled, Active, Landed, Cancelled)
- Departure and arrival delays
- Gate and terminal information
- Weather conditions at origin and destination

### External API Integration
- **Flight Status**: Real-time flight tracking
- **Airport Information**: Detailed airport data
- **Weather Data**: Current weather conditions

## Error Handling

### Common Error Responses
```json
{
    "message": "Error description"
}
```

### HTTP Status Codes
- **200**: Success
- **400**: Bad Request (validation errors)
- **404**: Not Found
- **500**: Internal Server Error

## Database Setup

### 1. Create Database
```sql
CREATE DATABASE airlinereservation_db;
USE airlinereservation_db;
```

### 2. Sample Data Insertion
```sql
-- Insert airports
INSERT INTO airport VALUES ('DEL', 'DEL001', 'Indira Gandhi International Airport', 'India');
INSERT INTO airport VALUES ('BOM', 'BOM001', 'Chhatrapati Shivaji Maharaj International Airport', 'India');
INSERT INTO airport VALUES ('BLR', 'BLR001', 'Kempegowda International Airport', 'India');

-- Insert flights
INSERT INTO flight VALUES ('AI101', 'DEL', 'BOM', '02:30:00');
INSERT INTO flight VALUES ('AI102', 'BOM', 'DEL', '02:30:00');
INSERT INTO flight VALUES ('AI103', 'DEL', 'BLR', '02:00:00');

-- Insert flight schedules
INSERT INTO flight_schedule VALUES ('SCH001', 'AI101', '10:00:00', '2024-01-15', '2024-01-15', '12:30:00');
INSERT INTO flight_schedule VALUES ('SCH002', 'AI102', '14:00:00', '2024-01-15', '2024-01-15', '16:30:00');
INSERT INTO flight_schedule VALUES ('SCH003', 'AI103', '08:00:00', '2024-01-15', '2024-01-15', '10:00:00');
```

## Testing the System

### 1. Start the Application
```bash
mvn spring-boot:run
```

### 2. Test Endpoints
Use Postman or any REST client to test the endpoints:

1. **Create airports first**
2. **Create flights**
3. **Search flights**
4. **Reschedule flights**
5. **Get flight details**

### 3. Verify Database
Check that data is properly stored in the database tables.

## Security Features

- JWT-based authentication
- CORS configuration for cross-origin requests
- Input validation and sanitization
- Exception handling for all operations

## Future Enhancements

1. **Booking System**: Passenger booking and seat management
2. **Payment Integration**: Online payment processing
3. **Notification System**: SMS/Email notifications for flight changes
4. **Admin Panel**: Web-based administration interface
5. **Mobile App**: Native mobile applications
6. **Analytics**: Flight performance and passenger analytics

## Support and Troubleshooting

### Common Issues
1. **Database Connection**: Ensure MySQL is running and credentials are correct
2. **Port Conflicts**: Check if port 8080 is available
3. **Missing Dependencies**: Run `mvn clean install` to resolve dependencies

### Logs
Check application logs for detailed error information and debugging.

---

This guide provides comprehensive information about the Flight Management System. Use the Postman examples to test all functionality and refer to the database schema for understanding the data structure.





