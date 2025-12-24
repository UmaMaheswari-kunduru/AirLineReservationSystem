# Date-Based Flight Search API

This document describes the API endpoints for searching flights by date only.

## Endpoints

### 1. Search Flights by Date (GET)

```
GET /api/flights/search/date/{bookingDate}
```

**Parameters:**
- `bookingDate` (path parameter): The date to search for flights in format `yyyy-MM-dd` (e.g., 2025-08-12)

**Example Request:**
```
GET /api/flights/search/date/2025-08-12
```

**Example Response:**
```json
[
  {
    "flightId": "AA123",
    "scheduleId": "SCH456",
    "startingTime": "08:00:00",
    "stoppingTime": "11:30:00",
    "startingDate": "2025-08-12",
    "stoppingDate": "2025-08-12",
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
    "startingDate": "2025-08-12",
    "stoppingDate": "2025-08-12",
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

### 2. Search Flights by Date (POST)

```
POST /api/flights/search/date
```

**Request Body:**
```json
{
  "bookingDate": "2025-08-12"
}
```

**Example Response:**
Same as the GET endpoint response.

## Error Responses

### Invalid Date Format

```
Status: 400 Bad Request
```

### No Flights Found

If no flights are found for the specified date, an empty array will be returned:

```json
[]
```

## Integration with Frontend

Frontend applications can use these endpoints to display all available flights for a specific date. This is useful for:

1. Showing a calendar view of flight availability
2. Displaying all flights for a selected date regardless of origin/destination
3. Allowing users to browse all flights on a specific date

## Date Format

All dates must be in the format `yyyy-MM-dd` (e.g., 2025-08-12).