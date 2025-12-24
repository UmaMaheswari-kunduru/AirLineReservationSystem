# Airline Reservation System

A comprehensive airline reservation system that allows users to search, book, and manage flight reservations with real-time flight data integration.

## Features

### User Features
- User registration and authentication
- Flight search based on origin, destination, and date
- Detailed flight information including:
  - Flight schedule (departure/arrival times)
  - Airport information
  - Real-time flight status
  - Weather conditions at origin and destination
  - Flight amenities
- Booking management
- Flight rescheduling

### Admin Features
- **Comprehensive Admin Panel** with full system management capabilities
- **Admin Authentication** with secure JWT-based login
- **Dashboard** with real-time statistics and system overview
- **Airport Management**: Create, view, and delete airports
- **Flight Management**: Create, update, delete flights and manage routes
- **Flight Schedule Management**: Create, update, delete flight schedules with pricing
- **Booking Management**: View all bookings and manage reservations
- **Passenger Management**: View and manage passenger information
- **User Management**: View and manage registered users
- **Data Integrity**: Prevents deletion of entities with dependencies

## Real-time Flight Data Integration

The system integrates with external flight data APIs to provide real-time information:

1. **Flight Status**: Get up-to-date information on flight status, delays, and gate changes
2. **Airport Information**: Detailed information about airports including terminals and gates
3. **Weather Information**: Current weather conditions at origin and destination airports

### API Configuration

To use the real-time flight data features, you need to configure the API keys in the `application.properties` file:

```properties
# Flight API configuration
flight.api.key=your_api_key_here
flight.api.url=https://api.aviationstack.com/v1
```

You can obtain an API key by signing up at [AviationStack](https://aviationstack.com/).

## Data Flow for Flight Booking

1. **User Search**: User provides origin, destination, and date
2. **Flight Search**: System queries the database for available flights matching the criteria
3. **Real-time Data Enhancement**: System enhances flight data with real-time information from external APIs
4. **Display Results**: User is presented with a list of available flights with detailed information
5. **Booking**: User selects a flight and completes the booking process

## Technical Implementation

### Flight Search and Display

The system uses a combination of database queries and real-time API calls to provide comprehensive flight information:

1. Basic flight data is retrieved from the database using JPA repositories
2. This data is enhanced with real-time information from external APIs
3. The combined data is returned to the user in a structured format

### Real-time Data Services

The `FlightDataService` class handles all interactions with external APIs:

- `getFlightStatus()`: Retrieves real-time status information for a specific flight
- `getAirportInfo()`: Retrieves detailed information about an airport
- `getAvailableFlights()`: Retrieves available flights between two airports on a specific date

## API Endpoints

### Admin Panel Endpoints

#### Authentication
- `POST /api/admin/signup` - Register new admin
- `POST /api/admin/signin` - Admin login

#### Dashboard
- `GET /api/admin/dashboard` - Get system statistics

#### Airport Management
- `POST /api/admin/airports` - Create airport
- `GET /api/admin/airports` - Get all airports
- `DELETE /api/admin/airports/{airportCode}` - Delete airport

#### Flight Management
- `POST /api/admin/flights` - Create flight
- `GET /api/admin/flights` - Get all flights
- `PUT /api/admin/flights` - Update flight
- `DELETE /api/admin/flights/{flightId}` - Delete flight

#### Flight Schedule Management
- `POST /api/admin/schedules` - Create flight schedule
- `GET /api/admin/schedules` - Get all flight schedules
- `PUT /api/admin/schedules/{scheduleId}` - Update flight schedule
- `DELETE /api/admin/schedules/{scheduleId}` - Delete flight schedule

#### Booking Management
- `GET /api/admin/bookings` - Get all bookings
- `DELETE /api/admin/bookings/{seatId}` - Delete booking

#### Passenger Management
- `GET /api/admin/passengers` - Get all passengers
- `DELETE /api/admin/passengers/{passengerId}` - Delete passenger

#### User Management
- `GET /api/admin/users` - Get all users
- `DELETE /api/admin/users/{passengerId}` - Delete user

### User Endpoints

#### Flight Search by Origin and Destination

```
POST /api/flights/search
```

Request body:
```json
{
  "fromAirport": "JFK",
  "toAirport": "LAX",
  "bookingDate": "2023-06-15"
}
```

Response:
```json
[
  {
    "flightId": "AA123",
    "scheduleId": "SCH456",
    "startingTime": "08:00:00",
    "stoppingTime": "11:30:00",
    "startingDate": "2023-06-15",
    "stoppingDate": "2023-06-15",
    "origin": "JFK",
    "originCity": "New York",
    "originCountry": "USA",
    "destination": "LAX",
    "destinationCity": "Los Angeles",
    "destinationCountry": "USA",
    "duration": "03:30:00",
    "flightStatus": "Scheduled",
    "price": 299.99,
    "availableSeats": 50
  }
]
```

### Flight Search by Date Only

```
GET /api/flights/search/date/{bookingDate}
```

Or

```
POST /api/flights/search/date
```

Request body (for POST):
```json
{
  "bookingDate": "2023-06-15"
}
```

Response (all flights on the specified date):
```json
[
  {
    "flightId": "AA123",
    "scheduleId": "SCH456",
    "startingTime": "08:00:00",
    "stoppingTime": "11:30:00",
    "startingDate": "2023-06-15",
    "stoppingDate": "2023-06-15",
    "origin": "JFK",
    "originCity": "New York",
    "originCountry": "USA",
    "destination": "LAX",
    "destinationCity": "Los Angeles",
    "destinationCountry": "USA",
    "duration": "03:30:00",
    "flightStatus": "Scheduled",
    "price": 299.99,
    "availableSeats": 50
  },
  {
    "flightId": "DL456",
    "scheduleId": "SCH789",
    "startingTime": "10:15:00",
    "stoppingTime": "13:45:00",
    "startingDate": "2023-06-15",
    "stoppingDate": "2023-06-15",
    "origin": "BOS",
    "originCity": "Boston",
    "originCountry": "USA",
    "destination": "MIA",
    "destinationCity": "Miami",
    "destinationCountry": "USA",
    "duration": "03:30:00",
    "flightStatus": "Scheduled",
    "price": 249.99,
    "availableSeats": 35
  }
]
```

### Detailed Flight Information

```
GET /api/flights/details/{scheduleId}
```

Response:
```json
{
  "flightInfo": {
    "flightId": "AA123",
    "scheduleId": "SCH456",
    "startingTime": "08:00:00",
    "stoppingTime": "11:30:00",
    "startingDate": "2023-06-15",
    "stoppingDate": "2023-06-15",
    "origin": "JFK",
    "originCity": "New York",
    "originCountry": "USA",
    "destination": "LAX",
    "destinationCity": "Los Angeles",
    "destinationCountry": "USA",
    "duration": "03:30:00",
    "flightStatus": "Scheduled",
    "price": 299.99,
    "availableSeats": 50
  },
  "originAirport": {
    "code": "JFK",
    "name": "John F. Kennedy International Airport",
    "city": "New York",
    "country": "USA",
    "terminal": "4",
    "gate": "B12",
    "timezone": "America/New_York"
  },
  "destinationAirport": {
    "code": "LAX",
    "name": "Los Angeles International Airport",
    "city": "Los Angeles",
    "country": "USA",
    "terminal": "5",
    "gate": "C15",
    "timezone": "America/Los_Angeles"
  },
  "status": {
    "status": "Scheduled",
    "departureDelayMinutes": 0,
    "arrivalDelayMinutes": 0,
    "lastUpdated": "2023-06-14 12:30:45"
  },
  "amenities": [
    "Wi-Fi",
    "In-flight Entertainment",
    "Meal Service",
    "Power Outlets"
  ],
  "originWeather": {
    "condition": "Sunny",
    "temperature": 25.0,
    "temperatureUnit": "C",
    "humidity": 60,
    "windSpeed": 10.0,
    "windSpeedUnit": "km/h"
  },
  "destinationWeather": {
    "condition": "Partly Cloudy",
    "temperature": 22.0,
    "temperatureUnit": "C",
    "humidity": 70,
    "windSpeed": 15.0,
    "windSpeedUnit": "km/h"
  }
}
```

## Setup and Installation

1. Clone the repository
2. Configure the database connection in `application.properties`
3. Configure the flight API keys in `application.properties`
4. Run the application using Maven: `mvn spring-boot:run`

## Admin Panel Setup

1. **Database Setup**: The admin panel requires the following database table:
   ```sql
   CREATE TABLE admin (
       admin_id BIGINT AUTO_INCREMENT PRIMARY KEY,
       username VARCHAR(255) UNIQUE NOT NULL,
       password VARCHAR(255) NOT NULL,
       email VARCHAR(255) UNIQUE NOT NULL,
       full_name VARCHAR(255),
       role VARCHAR(50) DEFAULT 'ADMIN',
       is_active BOOLEAN DEFAULT TRUE
   );
   ```

2. **Flight Schedule Table Updates**:
   ```sql
   ALTER TABLE flight_schedule 
   ADD COLUMN status VARCHAR(50),
   ADD COLUMN price DOUBLE;
   ```

3. **Admin Registration**: Use the admin signup endpoint to create your first admin account:
   ```bash
   curl -X POST http://localhost:8080/api/admin/signup \
     -H "Content-Type: application/json" \
     -d '{"username":"admin","password":"admin123","email":"admin@airline.com","fullName":"System Administrator"}'
   ```

4. **Testing**: Use the provided Postman collection (`Admin_Panel_Postman_Collection.json`) to test all admin endpoints.

## Documentation

- **Admin Panel Guide**: `ADMIN_PANEL_GUIDE.md` - Comprehensive guide for admin panel usage
- **Postman Collection**: `Admin_Panel_Postman_Collection.json` - Ready-to-use API collection
- **Quick Reference**: `QUICK_REFERENCE.md` - Quick API reference

## Dependencies

- Spring Boot
- Spring Security
- Spring Data JPA
- MySQL
- Jackson
- RestTemplate