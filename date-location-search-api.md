# Flight Search API Documentation

## GET /api/flights/search

This endpoint allows searching for flights based on date, origin, and destination. It supports both full search (with all parameters) and date-only search.

### Request Parameters

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| bookingDate | String | Yes | The date of the flight in format yyyy-MM-dd |
| fromAirport | String | No | The origin airport code |
| toAirport | String | No | The destination airport code |

### Response

A list of flight responses containing basic flight information.

### Example Requests

#### Search by Date Only

```
GET /api/flights/search?bookingDate=2023-12-25
```

#### Search by Date, Origin, and Destination

```
GET /api/flights/search?bookingDate=2023-12-25&fromAirport=JFK&toAirport=LAX
```

### Example Response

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
  },
  {
    "flightNumber": "DL456",
    "airline": "Delta Airlines",
    "origin": "JFK",
    "destination": "LAX",
    "startingDate": "2023-12-25",
    "startingTime": "14:30",
    "duration": "6h 15m",
    "price": 425.00,
    "availableSeats": 22
  }
]
```

### Error Responses

#### Bad Request (400)

Returned when:
- The booking date is missing or empty
- The date format is invalid (should be yyyy-MM-dd)

#### Not Found (404)

Returned when no flights match the search criteria.

## Integration with Frontend

Frontend applications can use this API to implement a flexible flight search feature that allows users to:

1. Search for all flights on a specific date
2. Search for flights between specific airports on a specific date

### Example JavaScript Usage

```javascript
// Search by date only
async function searchFlightsByDate(date) {
  const response = await fetch(`/api/flights/search?bookingDate=${date}`);
  if (response.ok) {
    const flights = await response.json();
    return flights;
  }
  throw new Error('Failed to fetch flights');
}

// Search by date, origin, and destination
async function searchFlights(date, origin, destination) {
  const response = await fetch(`/api/flights/search?bookingDate=${date}&fromAirport=${origin}&toAirport=${destination}`);
  if (response.ok) {
    const flights = await response.json();
    return flights;
  }
  throw new Error('Failed to fetch flights');
}
```

### Date Format Conversion

If your frontend uses a different date format (e.g., MM-DD-YYYY), you'll need to convert it to the required format (YYYY-MM-DD) before making the API call:

```javascript
function convertDateFormat(dateString) {
  // Convert from MM-DD-YYYY to YYYY-MM-DD
  const parts = dateString.split('-');
  if (parts.length === 3) {
    return `${parts[2]}-${parts[0]}-${parts[1]}`;
  }
  return dateString; // Return as-is if format doesn't match expected
}

// Usage
const userDate = '12-25-2023'; // MM-DD-YYYY
const apiDate = convertDateFormat(userDate); // 2023-12-25
```