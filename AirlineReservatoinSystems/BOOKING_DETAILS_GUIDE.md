# Booking Details Guide

## Overview
This guide explains how to check detailed information about flight bookings using the various API endpoints available in the Airline Reservation System.

## Available Endpoints

### 1. Get All Bookings
**URL:** `GET /api/bookings/all`  
**Description:** Retrieves all bookings in the system  
**Response:** List of all booking records

### 2. Get Basic Booking by Seat ID
**URL:** `GET /api/bookings/{seatId}`  
**Description:** Retrieves basic booking information for a specific seat  
**Example:** `GET /api/bookings/A1`  
**Response:** Basic booking information

### 3. Get Detailed Booking by Seat ID
**URL:** `GET /api/bookings/details/{seatId}`  
**Description:** Retrieves comprehensive booking details including passenger and flight information  
**Example:** `GET /api/bookings/details/A1`  
**Response:** Complete booking details with passenger and flight schedule information

### 4. Get Bookings by Passenger ID
**URL:** `GET /api/bookings/passenger/{passengerId}`  
**Description:** Retrieves all bookings for a specific passenger  
**Example:** `GET /api/bookings/passenger/1`  
**Response:** List of all bookings for the specified passenger

### 5. Get Bookings by Flight Schedule ID
**URL:** `GET /api/bookings/schedule/{scheduleId}`  
**Description:** Retrieves all bookings for a specific flight schedule  
**Example:** `GET /api/bookings/schedule/SCH001`  
**Response:** List of all bookings for the specified flight schedule

## Postman Examples

### Example 1: Get All Bookings
```
GET http://localhost:8080/api/bookings/all
```

### Example 2: Get Detailed Booking for Seat A1
```
GET http://localhost:8080/api/bookings/details/A1
```

### Example 3: Get All Bookings for Passenger ID 1
```
GET http://localhost:8080/api/bookings/passenger/1
```

### Example 4: Get All Bookings for Schedule SCH001
```
GET http://localhost:8080/api/bookings/schedule/SCH001
```

## Response Structure

### Basic Booking Response
```json
{
  "seatId": "A1",
  "date": "2024-01-15",
  "passengerId": 1,
  "scheduleId": "SCH001",
  "paymentId": "PAY123"
}
```

### Detailed Booking Response
```json
{
  "seatId": "A1",
  "date": "2024-01-15",
  "passengerId": 1,
  "scheduleId": "SCH001",
  "paymentId": "PAY123",
  "passenger": {
    "passengerId": 1,
    "firstName": "John",
    "lastName": "Doe",
    "passportNumber": "A12345678",
    "birthday": "1990-05-15",
    "age": 33
  },
  "flightSchedule": {
    "scheduleId": "SCH001",
    "flight": {
      "flightId": "AI101",
      "origin": "DEL",
      "destination": "BOM",
      "duration": "2h 15m"
    },
    "startingTime": "10:00",
    "startingDate": "2024-01-15",
    "stoppingDate": "2024-01-15",
    "stoppingTime": "12:15"
  }
}
```

## Use Cases

### 1. Passenger Checking Their Bookings
- Use `GET /api/bookings/passenger/{passengerId}` to see all bookings for a specific passenger
- This is useful for passengers to view their booking history

### 2. Staff Checking Specific Booking Details
- Use `GET /api/bookings/details/{seatId}` to get complete information about a specific booking
- This includes passenger details and flight schedule information

### 3. Flight Management
- Use `GET /api/bookings/schedule/{scheduleId}` to see all passengers on a specific flight
- Useful for flight attendants and ground staff

### 4. System Overview
- Use `GET /api/bookings/all` to get an overview of all bookings in the system
- Useful for administrative purposes

## Error Handling

### 404 Not Found
- Returned when a booking with the specified seat ID doesn't exist
- Returned when a passenger ID or schedule ID doesn't exist

### 500 Internal Server Error
- Returned when there's a server-side error processing the request

## Security Notes
- All booking endpoints require authentication (JWT token)
- Users can only access their own booking information
- Staff can access all booking information

## Testing Steps

1. **Start the Application**
   ```bash
   ./mvnw spring-boot:run
   ```

2. **Create Test Data**
   - First create airports, flights, schedules, and passengers
   - Then create a booking

3. **Test the Endpoints**
   - Use Postman to test each endpoint
   - Verify the response structure
   - Check error handling with invalid IDs

## Troubleshooting

### Common Issues

1. **Booking Not Found**
   - Ensure the seat ID exists in the database
   - Check if the booking was created successfully

2. **Null Associations**
   - The system now properly loads passenger and flight schedule information
   - If you still see null values, check the database relationships

3. **Authentication Errors**
   - Ensure you're using a valid JWT token
   - Check the security configuration

### Database Verification
```sql
-- Check if bookings exist
SELECT * FROM booking;

-- Check passenger associations
SELECT b.*, p.first_name, p.last_name 
FROM booking b 
JOIN passenger p ON b.passenger_id = p.passenger_id;

-- Check flight schedule associations
SELECT b.*, fs.starting_time, fs.starting_date 
FROM booking b 
JOIN flight_schedule fs ON b.schedule_id = fs.schedule_id;
```

## Next Steps
- Implement booking status updates
- Add booking cancellation functionality
- Implement seat selection validation
- Add booking confirmation emails





