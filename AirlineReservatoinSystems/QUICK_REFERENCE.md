# Quick Reference - Booking Details

## How to Check Booking Details

### 1. **Get All Bookings**
```
GET /api/bookings/all
```
- Returns list of all bookings in the system

### 2. **Get Basic Booking Info**
```
GET /api/bookings/{seatId}
```
- Example: `GET /api/bookings/A1`
- Returns basic booking information

### 3. **Get Detailed Booking Info** ⭐ **RECOMMENDED**
```
GET /api/bookings/details/{seatId}
```
- Example: `GET /api/bookings/details/A1`
- Returns complete booking details including:
  - Passenger information (name, passport, age)
  - Flight details (origin, destination, times, aircraft)
  - Schedule information

### 4. **Get Bookings by Passenger**
```
GET /api/bookings/passenger/{passengerId}
```
- Example: `GET /api/bookings/passenger/1`
- Returns all bookings for a specific passenger

### 5. **Get Bookings by Flight Schedule**
```
GET /api/bookings/schedule/{scheduleId}
```
- Example: `GET /api/bookings/schedule/SCH001`
- Returns all passengers on a specific flight

## Postman Testing

1. **Import** the `Postman_Collection.json` file
2. **Set base_url** variable to `http://localhost:8080`
3. **Test endpoints** in this order:
   - Create airports first
   - Create flights and schedules
   - Create passengers
   - Create bookings
   - Test booking detail endpoints

## Most Useful Endpoint

**`GET /api/bookings/details/{seatId}`** - This gives you everything:
- Who is sitting in the seat
- What flight they're on
- When it departs/arrives
- Where it's going
- Aircraft details

## Example Response
```json
{
  "seatId": "A1",
  "passenger": {
    "firstName": "John",
    "lastName": "Doe",
    "passportNumber": "A12345678"
  },
  "flightSchedule": {
    "flight": {
      "origin": "DEL",
      "destination": "BOM",
      "duration": "2h 15m"
    },
    "startingTime": "10:00",
    "startingDate": "2024-01-15"
  }
}
```





