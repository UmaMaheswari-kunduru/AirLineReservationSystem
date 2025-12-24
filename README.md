# Airline Reservation System

## Overview

This is a backend API for an Airline Reservation System that provides flight search, booking, and management capabilities. The system integrates with real-time flight data services to provide up-to-date information about flights, airports, and weather conditions.

## Features

- Flight search by date, origin, and destination
- Real-time flight status information
- Detailed flight information including airport details
- Booking management

## API Endpoints

### Flight Search

#### POST /api/flights/search

Search for flights based on origin, destination, and date.

**Request Body:**

```json
{
  "fromAirport": "JFK",
  "toAirport": "LAX",
  "bookingDate": "2023-12-25"
}
```

**Response:**

```json
[
  {
    "flightNumber": "AA123",
    "airline": "American Airlines",
    "origin": "JFK",
    "destination": "LAX",
    "startingDate": "2023-12-25",
    "startingTime": "08:00",
    "duration": "6h 30m",
    "price": 350.00,
    "availableSeats": 45
  }
]
```

#### GET /api/flights/search

Search for flights based on date, with optional origin and destination parameters.

**Request Parameters:**

- `bookingDate` (required): The date of the flight in format yyyy-MM-dd
- `fromAirport` (optional): The origin airport code
- `toAirport` (optional): The destination airport code

**Example Requests:**

```
GET /api/flights/search?bookingDate=2023-12-25
```

```
GET /api/flights/search?bookingDate=2023-12-25&fromAirport=JFK&toAirport=LAX
```

**Response:**

Same as POST /api/flights/search

#### GET /api/flights/search/date/{bookingDate}

Search for flights based on date only.

**Example Request:**

```
GET /api/flights/search/date/2023-12-25
```

**Response:**

Same as POST /api/flights/search

#### POST /api/flights/search/date

Search for flights based on date only using POST method.

**Request Body:**

```json
{
  "bookingDate": "2023-12-25"
}
```

**Response:**

Same as POST /api/flights/search

### Flight Details

#### GET /api/flights/details/{scheduleId}

Get detailed information about a specific flight.

**Example Request:**

```
GET /api/flights/details/FS123
```

**Response:**

```json
{
  "flightInfo": {
    "flightNumber": "AA123",
    "airline": "American Airlines",
    "origin": "JFK",
    "destination": "LAX",
    "startingDate": "2023-12-25",
    "startingTime": "08:00",
    "duration": "6h 30m",
    "price": 350.00,
    "availableSeats": 45
  },
  "originAirport": {
    "code": "JFK",
    "name": "John F. Kennedy International Airport",
    "city": "New York",
    "country": "USA",
    "timezone": "America/New_York",
    "terminal": "4",
    "gate": "B12"
  },
  "destinationAirport": {
    "code": "LAX",
    "name": "Los Angeles International Airport",
    "city": "Los Angeles",
    "country": "USA",
    "timezone": "America/Los_Angeles",
    "terminal": "5",
    "gate": "C15"
  },
  "flightStatus": {
    "status": "On Time",
    "actualDepartureTime": "08:00",
    "estimatedArrivalTime": "14:30"
  },
  "amenities": ["Wi-Fi", "Power Outlets", "In-Flight Entertainment", "Meal Service"],
  "weatherInfo": {
    "origin": {
      "temperature": 45,
      "conditions": "Partly Cloudy",
      "windSpeed": 10
    },
    "destination": {
      "temperature": 75,
      "conditions": "Sunny",
      "windSpeed": 5
    }
  }
}
```

## Date Format

All date parameters should be in the format `yyyy-MM-dd`. If your frontend uses a different format (e.g., MM-DD-YYYY), you'll need to convert it before making API calls.

## Error Handling

The API returns appropriate HTTP status codes:

- 200 OK: Request successful
- 400 Bad Request: Invalid parameters
- 404 Not Found: Resource not found
- 500 Internal Server Error: Server-side error

## Setup and Configuration

1. Clone the repository
2. Configure application.properties with your database settings
3. Run the application using Maven: `mvn spring-boot:run`

## Dependencies

- Spring Boot
- Spring Data JPA
- Spring Web
- H2 Database (for development)
- RestTemplate for external API calls