# Admin Panel Guide

## Overview
The Admin Panel provides comprehensive management capabilities for the Airline Reservation System. Admins can manage all aspects of the system including flights, airports, bookings, passengers, and users.

## Admin Authentication

### Admin Registration
**Endpoint:** `POST /api/admin/signup`
```json
{
    "username": "admin",
    "password": "admin123",
    "email": "admin@airline.com",
    "fullName": "System Administrator"
}
```

### Admin Login
**Endpoint:** `POST /api/admin/signin`
```json
{
    "username": "admin",
    "password": "admin123"
}
```

**Response:**
```json
{
    "accessToken": "jwt_token_here",
    "tokenType": "Bearer",
    "adminId": 1,
    "username": "admin",
    "email": "admin@airline.com",
    "fullName": "System Administrator",
    "roles": ["ADMIN"]
}
```

## Dashboard

### Get Dashboard Statistics
**Endpoint:** `GET /api/admin/dashboard`

**Response:**
```json
{
    "totalAirports": 10,
    "totalFlights": 25,
    "totalSchedules": 50,
    "totalBookings": 100,
    "totalPassengers": 80,
    "totalUsers": 75,
    "totalAdmins": 3
}
```

## Airport Management

### Create Airport
**Endpoint:** `POST /api/admin/airports`
```json
{
    "airportCode": "JFK",
    "locationId": "NYC001",
    "description": "John F. Kennedy International Airport",
    "country": "USA"
}
```

### Get All Airports
**Endpoint:** `GET /api/admin/airports`

### Delete Airport
**Endpoint:** `DELETE /api/admin/airports/{airportCode}`

## Flight Management

### Create Flight
**Endpoint:** `POST /api/admin/flights`
```json
{
    "flightId": "FL001",
    "originAirportCode": "JFK",
    "destinationAirportCode": "LAX",
    "duration": "06:30:00"
}
```

### Get All Flights
**Endpoint:** `GET /api/admin/flights`

### Update Flight
**Endpoint:** `PUT /api/admin/flights`
```json
{
    "flightId": "FL001",
    "originAirportCode": "JFK",
    "destinationAirportCode": "LAX",
    "duration": "07:00:00"
}
```

### Delete Flight
**Endpoint:** `DELETE /api/admin/flights/{flightId}`

## Flight Schedule Management

### Create Flight Schedule
**Endpoint:** `POST /api/admin/schedules`
**Parameters:**
- `scheduleId`: String
- `flightId`: String
- `startingTime`: Time (HH:mm:ss)
- `startingDate`: Date (yyyy-MM-dd)
- `stoppingDate`: Date (yyyy-MM-dd)
- `stoppingTime`: Time (HH:mm:ss)
- `status`: String
- `price`: Double

### Get All Flight Schedules
**Endpoint:** `GET /api/admin/schedules`

### Update Flight Schedule
**Endpoint:** `PUT /api/admin/schedules/{scheduleId}`
**Parameters:** Same as create

### Delete Flight Schedule
**Endpoint:** `DELETE /api/admin/schedules/{scheduleId}`

## Booking Management

### Get All Bookings
**Endpoint:** `GET /api/admin/bookings`

### Delete Booking
**Endpoint:** `DELETE /api/admin/bookings/{seatId}`

## Passenger Management

### Get All Passengers
**Endpoint:** `GET /api/admin/passengers`

### Delete Passenger
**Endpoint:** `DELETE /api/admin/passengers/{passengerId}`

## User Management

### Get All Users
**Endpoint:** `GET /api/admin/users`

### Delete User
**Endpoint:** `DELETE /api/admin/users/{passengerId}`

## Security Features

### JWT Authentication
- All admin endpoints (except auth) require JWT token
- Include token in Authorization header: `Bearer <token>`

### Role-Based Access
- Admin role required for all operations
- Password encryption using BCrypt

## Error Handling

### Common Error Responses
```json
{
    "message": "Error: Flight not found!"
}
```

```json
{
    "message": "Error: Cannot delete airport as it is used in flights!"
}
```

## Database Schema Updates

### Admin Table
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

### Flight Schedule Table Updates
```sql
ALTER TABLE flight_schedule 
ADD COLUMN status VARCHAR(50),
ADD COLUMN price DOUBLE;
```

## Usage Examples

### 1. Admin Login Flow
```bash
# Register admin
curl -X POST http://localhost:8080/api/admin/signup \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123","email":"admin@airline.com","fullName":"System Admin"}'

# Login
curl -X POST http://localhost:8080/api/admin/signin \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'
```

### 2. Create Airport
```bash
curl -X POST http://localhost:8080/api/admin/airports \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <jwt_token>" \
  -d '{"airportCode":"LAX","locationId":"LA001","description":"Los Angeles International Airport","country":"USA"}'
```

### 3. Create Flight
```bash
curl -X POST http://localhost:8080/api/admin/flights \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <jwt_token>" \
  -d '{"flightId":"FL001","originAirportCode":"JFK","destinationAirportCode":"LAX","duration":"06:30:00"}'
```

### 4. Create Flight Schedule
```bash
curl -X POST "http://localhost:8080/api/admin/schedules?scheduleId=SCH001&flightId=FL001&startingTime=10:00:00&startingDate=2024-01-15&stoppingDate=2024-01-15&stoppingTime=16:30:00&status=ON_TIME&price=299.99" \
  -H "Authorization: Bearer <jwt_token>"
```

## Best Practices

1. **Security**
   - Use strong passwords for admin accounts
   - Regularly rotate JWT tokens
   - Monitor admin activities

2. **Data Management**
   - Always check dependencies before deletion
   - Validate input data
   - Maintain data integrity

3. **Error Handling**
   - Provide meaningful error messages
   - Log all admin operations
   - Implement proper validation

## Troubleshooting

### Common Issues

1. **JWT Token Expired**
   - Re-authenticate to get new token

2. **Cannot Delete Entity**
   - Check if entity has dependencies
   - Remove dependencies first

3. **Validation Errors**
   - Check required fields
   - Verify data formats

## API Testing

Use the provided Postman collection or test with curl commands. All endpoints return appropriate HTTP status codes:

- `200 OK`: Success
- `201 Created`: Resource created
- `400 Bad Request`: Validation error
- `401 Unauthorized`: Authentication required
- `403 Forbidden`: Access denied
- `404 Not Found`: Resource not found
- `500 Internal Server Error`: Server error
