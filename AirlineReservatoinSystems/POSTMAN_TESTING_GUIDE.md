# Postman Testing Guide - Airline Flight Management System

## 🚀 **Quick Start - Test These APIs First**

### **Base URL:** `http://localhost:8080`

---

## **1. Airport Management APIs**

### **Create Airport**
```
POST http://localhost:8080/api/airports/create
Content-Type: application/json

{
    "airportCode": "DEL",
    "locationId": "DEL001",
    "description": "Indira Gandhi International Airport",
    "country": "India"
}
```

### **Get All Airports**
```
GET http://localhost:8080/api/airports/all
```

---

## **2. Flight Management APIs**

### **Create Flight**
```
POST http://localhost:8080/api/flights/create
Content-Type: application/json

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

### **Get All Flights**
```
GET http://localhost:8080/api/flights/all
```

### **Get Flight by ID**
```
GET http://localhost:8080/api/flights/AI101
```

### **Update Flight**
```
PUT http://localhost:8080/api/flights/AI101
Content-Type: application/json

{
    "flightId": "AI101",
    "originAirportCode": "DEL",
    "destinationAirportCode": "BOM",
    "duration": "02:45:00",
    "scheduleId": "SCH001",
    "startingTime": "10:00:00",
    "startingDate": "2024-01-15",
    "stoppingDate": "2024-01-15",
    "stoppingTime": "12:45:00",
    "price": 350.00,
    "totalSeats": 180,
    "aircraftModel": "Boeing 737",
    "flightStatus": "Scheduled"
}
```

### **Delete Flight**
```
DELETE http://localhost:8080/api/flights/AI101
```

---

## **3. Flight Scheduling APIs**

### **Reschedule Flight**
```
PUT http://localhost:8080/api/flights/SCH001/reschedule
Content-Type: application/json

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

---

## **4. Flight Search APIs**

### **Search Flights**
```
POST http://localhost:8080/api/flights/search
Content-Type: application/json

{
    "fromAirport": "DEL",
    "toAirport": "BOM",
    "bookingDate": "2024-01-15"
}
```

### **Search Flights by Date**
```
GET http://localhost:8080/api/flights/search/date/2024-01-15
```

### **Get Flight Details**
```
GET http://localhost:8080/api/flights/details/SCH001
```

---

## **5. Flight Filtering APIs**

### **Get Flights by Origin**
```
GET http://localhost:8080/api/flights/origin/DEL
```

### **Get Flights by Destination**
```
GET http://localhost:8080/api/flights/destination/BOM
```

### **Get Flights by Status**
```
GET http://localhost:8080/api/flights/status/Scheduled
```

---

## **🔧 Testing Steps**

### **Step 1: Start the Application**
```bash
./mvnw spring-boot:run
```

### **Step 2: Test in Order**
1. **Create Airports First** (DEL, BOM, BLR)
2. **Create Flights** using the airport codes
3. **Search and Filter** flights
4. **Reschedule** flights if needed

### **Step 3: Sample Data Sequence**

#### **1. Create Airports:**
```json
// Airport 1
POST /api/airports/create
{
    "airportCode": "DEL",
    "locationId": "DEL001",
    "description": "Indira Gandhi International Airport",
    "country": "India"
}

// Airport 2
POST /api/airports/create
{
    "airportCode": "BOM",
    "locationId": "BOM001",
    "description": "Chhatrapati Shivaji Maharaj International Airport",
    "country": "India"
}

// Airport 3
POST /api/airports/create
{
    "airportCode": "BLR",
    "locationId": "BLR001",
    "description": "Kempegowda International Airport",
    "country": "India"
}
```

#### **2. Create Flights:**
```json
// Flight 1: DEL to BOM
POST /api/flights/create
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

// Flight 2: BOM to DEL
POST /api/flights/create
{
    "flightId": "AI102",
    "originAirportCode": "BOM",
    "destinationAirportCode": "DEL",
    "duration": "02:30:00",
    "scheduleId": "SCH002",
    "startingTime": "14:00:00",
    "startingDate": "2024-01-15",
    "stoppingDate": "2024-01-15",
    "stoppingTime": "16:30:00",
    "price": 299.99,
    "totalSeats": 180,
    "aircraftModel": "Boeing 737",
    "flightStatus": "Scheduled"
}
```

---

## **📱 Postman Collection Import**

1. **Download** the `Postman_Collection.json` file
2. **Import** into Postman
3. **Set Environment Variable:**
   - Key: `base_url`
   - Value: `http://localhost:8080`

---

## **✅ Expected Responses**

### **Success Response:**
```json
{
    "message": "Airport created successfully: DEL"
}
```

### **Error Response:**
```json
{
    "message": "Failed to create airport: Airport code already exists"
}
```

---

## **🚨 Troubleshooting**

### **If you still get 403 Forbidden:**
1. **Restart the application** after security changes
2. **Check application logs** for errors
3. **Verify database connection**
4. **Ensure all required fields** are provided in JSON

### **Common Issues:**
- **Missing fields** in JSON request
- **Invalid date format** (use YYYY-MM-DD)
- **Invalid time format** (use HH:MM:SS)
- **Airport codes** must exist before creating flights

---

## **🎯 Quick Test Commands**

### **Test Airport Creation:**
```bash
curl -X POST http://localhost:8080/api/airports/create \
  -H "Content-Type: application/json" \
  -d '{
    "airportCode": "DEL",
    "locationId": "DEL001",
    "description": "Indira Gandhi International Airport",
    "country": "India"
  }'
```

### **Test Flight Creation:**
```bash
curl -X POST http://localhost:8080/api/flights/create \
  -H "Content-Type: application/json" \
  -d '{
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
  }'
```

---

**Now your APIs should work without authentication issues!** 🎉






