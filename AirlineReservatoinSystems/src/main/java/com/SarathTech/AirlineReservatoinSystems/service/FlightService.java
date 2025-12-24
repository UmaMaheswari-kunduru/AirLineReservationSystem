package com.SarathTech.AirlineReservatoinSystems.service;

import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.SarathTech.AirlineReservatoinSystems.dto.request.CreateFlightRequest;
import com.SarathTech.AirlineReservatoinSystems.dto.request.FlightRescheduleRequest;
import com.SarathTech.AirlineReservatoinSystems.dto.response.DetailedFlightResponse;
import com.SarathTech.AirlineReservatoinSystems.dto.response.FlightResponse;
import com.SarathTech.AirlineReservatoinSystems.dto.response.SearchResponse;
import com.SarathTech.AirlineReservatoinSystems.model.Airport;
import com.SarathTech.AirlineReservatoinSystems.model.Flight;
import com.SarathTech.AirlineReservatoinSystems.model.FlightSchedule;
import com.SarathTech.AirlineReservatoinSystems.repository.AirportRepository;
import com.SarathTech.AirlineReservatoinSystems.repository.FlightRepository;
import com.SarathTech.AirlineReservatoinSystems.repository.FlightScheduleRepository;

@Service
public class FlightService {

    @Autowired
    private FlightScheduleRepository flightScheduleRepository;
    
    @Autowired
    private FlightRepository flightRepository;
    
    @Autowired
    private AirportRepository airportRepository;
    
    @Autowired
    private FlightDataService flightDataService;

    // Create new flight
    public String createFlight(CreateFlightRequest request) {
        try {
            // Check if airports exist
            Airport originAirport = airportRepository.findById(request.getOriginAirportCode())
                    .orElseThrow(() -> new RuntimeException("Origin airport not found: " + request.getOriginAirportCode()));
            
            Airport destinationAirport = airportRepository.findById(request.getDestinationAirportCode())
                    .orElseThrow(() -> new RuntimeException("Destination airport not found: " + request.getDestinationAirportCode()));

            // Create Flight entity
            Flight flight = new Flight();
            flight.setFlightId(request.getFlightId());
            flight.setOrigin(originAirport);
            flight.setDestination(destinationAirport);
            flight.setDuration(request.getDuration());

            // Save flight
            Flight savedFlight = flightRepository.save(flight);

            // Create FlightSchedule entity
            FlightSchedule flightSchedule = new FlightSchedule();
            flightSchedule.setScheduleId(request.getScheduleId());
            flightSchedule.setFlight(savedFlight);
            flightSchedule.setStartingTime(request.getStartingTime());
            flightSchedule.setStartingDate(request.getStartingDate());
            flightSchedule.setStoppingDate(request.getStoppingDate());
            flightSchedule.setStoppingTime(request.getStoppingTime());

            // Save flight schedule
            FlightSchedule savedSchedule = flightScheduleRepository.save(flightSchedule);

            return "Flight " + savedFlight.getFlightId() + " with schedule " + savedSchedule.getScheduleId() + " created successfully";
        } catch (Exception e) {
            throw new RuntimeException("Failed to create flight: " + e.getMessage());
        }
    }

    // Get all flights
    public List<FlightResponse> getAllFlights() {
        List<FlightSchedule> allSchedules = flightScheduleRepository.findAll();
        return allSchedules.stream()
                .map(this::mapToFlightResponse)
                .collect(Collectors.toList());
    }

    // Get flight by ID
    public FlightResponse getFlightById(String flightId) {
        Optional<Flight> flight = flightRepository.findById(flightId);
        if (flight.isPresent()) {
            // Find the first schedule for this flight
            List<FlightSchedule> schedules = flightScheduleRepository.findAll().stream()
                    .filter(schedule -> schedule.getFlight().getFlightId().equals(flightId))
                    .collect(Collectors.toList());
            
            if (!schedules.isEmpty()) {
                return mapToFlightResponse(schedules.get(0));
            }
        }
        return null;
    }

    // Update flight
    public String updateFlight(String flightId, CreateFlightRequest request) {
        try {
            Optional<Flight> existingFlight = flightRepository.findById(flightId);
            if (!existingFlight.isPresent()) {
                throw new RuntimeException("Flight not found: " + flightId);
            }

            Flight flight = existingFlight.get();
            
            // Update flight details
            Airport originAirport = airportRepository.findById(request.getOriginAirportCode())
                    .orElseThrow(() -> new RuntimeException("Origin airport not found: " + request.getOriginAirportCode()));
            
            Airport destinationAirport = airportRepository.findById(request.getDestinationAirportCode())
                    .orElseThrow(() -> new RuntimeException("Destination airport not found: " + request.getDestinationAirportCode()));

            flight.setOrigin(originAirport);
            flight.setDestination(destinationAirport);
            flight.setDuration(request.getDuration());

            // Save updated flight
            flightRepository.save(flight);

            // Update schedule if scheduleId matches
            Optional<FlightSchedule> existingSchedule = flightScheduleRepository.findById(request.getScheduleId());
            if (existingSchedule.isPresent()) {
                FlightSchedule schedule = existingSchedule.get();
                schedule.setStartingTime(request.getStartingTime());
                schedule.setStartingDate(request.getStartingDate());
                schedule.setStoppingDate(request.getStoppingDate());
                schedule.setStoppingTime(request.getStoppingTime());
                flightScheduleRepository.save(schedule);
            }

            return "Flight " + flightId + " updated successfully";
        } catch (Exception e) {
            throw new RuntimeException("Failed to update flight: " + e.getMessage());
        }
    }

    // Delete flight
    public String deleteFlight(String flightId) {
        try {
            // Delete all schedules for this flight first
            List<FlightSchedule> schedules = flightScheduleRepository.findAll().stream()
                    .filter(schedule -> schedule.getFlight().getFlightId().equals(flightId))
                    .collect(Collectors.toList());
            
            for (FlightSchedule schedule : schedules) {
                flightScheduleRepository.delete(schedule);
            }

            // Delete the flight
            flightRepository.deleteById(flightId);
            return "Flight " + flightId + " deleted successfully";
        } catch (Exception e) {
            throw new RuntimeException("Failed to delete flight: " + e.getMessage());
        }
    }

    // Reschedule flight
    public String rescheduleFlight(String scheduleId, FlightRescheduleRequest request) {
        try {
            Optional<FlightSchedule> existingSchedule = flightScheduleRepository.findById(scheduleId);
            if (!existingSchedule.isPresent()) {
                throw new RuntimeException("Flight schedule not found: " + scheduleId);
            }

            FlightSchedule schedule = existingSchedule.get();
            
            // Update schedule with new times and dates using helper methods
            if (request.getNewStartingDate() != null && !request.getNewStartingDate().isEmpty()) {
                schedule.setStartingDate(request.getNewStartingDateAsDate());
            }
            if (request.getNewStoppingDate() != null && !request.getNewStoppingDate().isEmpty()) {
                schedule.setStoppingDate(request.getNewStoppingDateAsDate());
            }
            if (request.getNewStartingTime() != null && !request.getNewStartingTime().isEmpty()) {
                schedule.setStartingTime(request.getNewStartingTimeAsTime());
            }
            if (request.getNewStoppingTime() != null && !request.getNewStoppingTime().isEmpty()) {
                schedule.setStoppingTime(request.getNewStoppingTimeAsTime());
            }

            // Save updated schedule
            flightScheduleRepository.save(schedule);

            return "Flight schedule " + scheduleId + " rescheduled successfully";
        } catch (ParseException e) {
            throw new RuntimeException("Invalid date or time format: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Failed to reschedule flight: " + e.getMessage());
        }
    }

    // Get flights by origin airport
    public List<FlightResponse> getFlightsByOrigin(String airportCode) {
        List<FlightSchedule> schedules = flightScheduleRepository.findAll().stream()
                .filter(schedule -> schedule.getFlight().getOrigin().getAirportCode().equals(airportCode))
                .collect(Collectors.toList());
        
        return schedules.stream()
                .map(this::mapToFlightResponse)
                .collect(Collectors.toList());
    }

    // Get flights by destination airport
    public List<FlightResponse> getFlightsByDestination(String airportCode) {
        List<FlightSchedule> schedules = flightScheduleRepository.findAll().stream()
                .filter(schedule -> schedule.getFlight().getDestination().getAirportCode().equals(airportCode))
                .collect(Collectors.toList());
        
        return schedules.stream()
                .map(this::mapToFlightResponse)
                .collect(Collectors.toList());
    }

    // Get flights by status
    public List<FlightResponse> getFlightsByStatus(String status) {
        List<FlightSchedule> allSchedules = flightScheduleRepository.findAll();
        
        return allSchedules.stream()
                .filter(schedule -> {
                    try {
                        Map<String, Object> flightStatus = flightDataService.getFlightStatus(schedule.getFlight().getFlightId());
                        return flightStatus.containsKey("status") && 
                               flightStatus.get("status").toString().equalsIgnoreCase(status);
                    } catch (Exception e) {
                        return "Scheduled".equalsIgnoreCase(status); // Default status
                    }
                })
                .map(this::mapToFlightResponse)
                .collect(Collectors.toList());
    }

    // Search flights by origin, destination, and date
    public List<FlightResponse> searchFlights(String fromAirport, String toAirport, String bookingDate) {
        try {
            Date parsedDate = parseDate(bookingDate);
            
            List<FlightSchedule> flights = flightScheduleRepository.findFlights(fromAirport, toAirport, parsedDate);
            
            return flights.stream().map(this::mapToFlightResponse).collect(Collectors.toList());
        } catch (ParseException e) {
            throw new IllegalArgumentException("Invalid date format. Please use yyyy-MM-dd or MM-dd-yyyy", e);
        }
    }
    
    // Search flights by date only
    public List<FlightResponse> searchFlightsByDate(String bookingDate) {
        try {
            Date parsedDate = parseDate(bookingDate);
            
            List<FlightSchedule> flights = flightScheduleRepository.findFlightsByDate(parsedDate);
            
            return flights.stream().map(this::mapToFlightResponse).collect(Collectors.toList());
        } catch (ParseException e) {
            throw new IllegalArgumentException("Invalid date format. Please use yyyy-MM-dd or MM-dd-yyyy", e);
        }
    }
    
    // Enhanced search with alternative suggestions
    public SearchResponse searchFlightsWithAlternatives(String fromAirport, String toAirport, String bookingDate) {
        try {
            Date parsedDate = parseDate(bookingDate);
            String searchQuery = fromAirport + " to " + toAirport + " on " + bookingDate;
            
            List<FlightSchedule> flights = flightScheduleRepository.findFlights(fromAirport, toAirport, parsedDate);
            
            if (flights != null && !flights.isEmpty()) {
                // Found flights - return success response
                List<FlightResponse> flightResponses = flights.stream()
                    .map(this::mapToFlightResponse)
                    .collect(Collectors.toList());
                return new SearchResponse(flightResponses, searchQuery);
            } else {
                // No flights found - provide alternatives
                List<String> alternativeRoutes = findAlternativeRoutes(fromAirport, toAirport);
                List<String> nearbyAirports = findNearbyAirports(fromAirport, toAirport);
                List<String> alternativeDates = findAlternativeDates(bookingDate);
                
                return new SearchResponse(searchQuery, alternativeRoutes, nearbyAirports, alternativeDates);
            }
        } catch (ParseException e) {
            throw new IllegalArgumentException("Invalid date format. Please use yyyy-MM-dd or MM-dd-yyyy", e);
        }
    }
    
    // Find alternative routes (one-stop flights)
    private List<String> findAlternativeRoutes(String fromAirport, String toAirport) {
        List<String> alternatives = new ArrayList<>();
        
        // Get all available airports
        List<String> allAirports = getAllAvailableAirports();
        
        // Find one-stop routes
        for (String hub : allAirports) {
            if (!hub.equals(fromAirport) && !hub.equals(toAirport)) {
                // Check if there are flights from origin to hub
                boolean hasOriginToHub = hasFlightsBetween(fromAirport, hub);
                // Check if there are flights from hub to destination
                boolean hasHubToDestination = hasFlightsBetween(hub, toAirport);
                
                if (hasOriginToHub && hasHubToDestination) {
                    alternatives.add(fromAirport + " → " + hub + " → " + toAirport);
                }
            }
        }
        
        return alternatives.stream().limit(5).collect(Collectors.toList()); // Limit to 5 suggestions
    }
    
    // Find nearby airports
    private List<String> findNearbyAirports(String fromAirport, String toAirport) {
        List<String> nearbyAirports = new ArrayList<>();
        
        // Define nearby airports (in a real system, this would come from a database)
        Map<String, List<String>> nearbyAirportMap = new HashMap<>();
        nearbyAirportMap.put("DEL", Arrays.asList("BOM", "BLR", "HYD"));
        nearbyAirportMap.put("BOM", Arrays.asList("DEL", "BLR", "HYD"));
        nearbyAirportMap.put("BLR", Arrays.asList("DEL", "BOM", "HYD"));
        nearbyAirportMap.put("HYD", Arrays.asList("DEL", "BOM", "BLR"));
        
        // Add nearby airports for origin
        if (nearbyAirportMap.containsKey(fromAirport)) {
            nearbyAirports.addAll(nearbyAirportMap.get(fromAirport));
        }
        
        // Add nearby airports for destination
        if (nearbyAirportMap.containsKey(toAirport)) {
            nearbyAirports.addAll(nearbyAirportMap.get(toAirport));
        }
        
        return nearbyAirports.stream().distinct().limit(3).collect(Collectors.toList());
    }
    
    // Find alternative dates (±3 days)
    private List<String> findAlternativeDates(String bookingDate) {
        List<String> alternativeDates = new ArrayList<>();
        
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date originalDate = sdf.parse(bookingDate);
            Calendar cal = Calendar.getInstance();
            cal.setTime(originalDate);
            
            // Add dates ±3 days
            for (int i = -3; i <= 3; i++) {
                if (i == 0) continue; // Skip original date
                
                Calendar altCal = (Calendar) cal.clone();
                altCal.add(Calendar.DATE, i);
                
                // Only add future dates
                if (altCal.after(Calendar.getInstance())) {
                    alternativeDates.add(sdf.format(altCal.getTime()));
                }
            }
        } catch (ParseException e) {
            // If date parsing fails, return empty list
        }
        
        return alternativeDates.stream().limit(5).collect(Collectors.toList());
    }
    
    // Helper method to get all available airports
    private List<String> getAllAvailableAirports() {
        // In a real system, this would query the airport repository
        return Arrays.asList("DEL", "BOM", "BLR", "HYD", "MAA", "CCU", "COK", "GOI");
    }
    
    // Helper method to check if flights exist between two airports
    private boolean hasFlightsBetween(String fromAirport, String toAirport) {
        List<FlightSchedule> allSchedules = flightScheduleRepository.findAll();
        return allSchedules.stream()
            .anyMatch(schedule -> 
                schedule.getFlight().getOrigin().getAirportCode().equals(fromAirport) &&
                schedule.getFlight().getDestination().getAirportCode().equals(toAirport));
    }
    
    /**
     * Parses a date string in either yyyy-MM-dd or MM-dd-yyyy format.
     * 
     * @param dateString the date string to parse
     * @return the parsed Date object
     * @throws ParseException if the date string cannot be parsed
     */
    private Date parseDate(String dateString) throws ParseException {
        // First try yyyy-MM-dd format
        try {
            SimpleDateFormat isoFormat = new SimpleDateFormat("yyyy-MM-dd");
            isoFormat.setLenient(false);
            return isoFormat.parse(dateString);
        } catch (ParseException e) {
            // If that fails, try MM-dd-yyyy format
            SimpleDateFormat usFormat = new SimpleDateFormat("MM-dd-yyyy");
            usFormat.setLenient(false);
            return usFormat.parse(dateString);
        }
    }
    
    // Get detailed flight information
    public DetailedFlightResponse getDetailedFlightInfo(String scheduleId) {
        // Find the flight schedule by ID
        FlightSchedule flightSchedule = flightScheduleRepository.findById(scheduleId).orElse(null);
        if (flightSchedule == null) {
            return null;
        }
        
        // Create detailed flight response
        DetailedFlightResponse detailedResponse = new DetailedFlightResponse();
        
        // Set basic flight information
        FlightResponse basicFlightInfo = mapToFlightResponse(flightSchedule);
        detailedResponse.setFlightInfo(basicFlightInfo);
        
        // Set origin airport details
        DetailedFlightResponse.AirportDetails originDetails = new DetailedFlightResponse.AirportDetails();
        String originCode = flightSchedule.getFlight().getOrigin().getAirportCode();
        originDetails.setCode(originCode);
        originDetails.setCity(flightSchedule.getFlight().getOrigin().getDescription());
        originDetails.setCountry(flightSchedule.getFlight().getOrigin().getCountry());
        
        // Try to get additional origin airport information from real-time API
        try {
            Map<String, Object> originInfo = flightDataService.getAirportInfo(originCode);
            if (originInfo != null && !originInfo.containsKey("error")) {
                if (originInfo.containsKey("name")) {
                    originDetails.setName(originInfo.get("name").toString());
                }
                if (originInfo.containsKey("timezone")) {
                    originDetails.setTimezone(originInfo.get("timezone").toString());
                }
                // Terminal and gate would typically come from real-time flight status
                originDetails.setTerminal("TBD");
                originDetails.setGate("TBD");
            }
        } catch (Exception e) {
            // If API call fails, use default values
            originDetails.setName(flightSchedule.getFlight().getOrigin().getDescription() + " Airport");
            originDetails.setTimezone("UTC"); // Default timezone
            originDetails.setTerminal("TBD");
            originDetails.setGate("TBD");
        }
        detailedResponse.setOriginAirport(originDetails);
        
        // Set destination airport details
        DetailedFlightResponse.AirportDetails destinationDetails = new DetailedFlightResponse.AirportDetails();
        String destinationCode = flightSchedule.getFlight().getDestination().getAirportCode();
        destinationDetails.setCode(destinationCode);
        destinationDetails.setCity(flightSchedule.getFlight().getDestination().getDescription());
        destinationDetails.setCountry(flightSchedule.getFlight().getDestination().getCountry());
        
        // Try to get additional destination airport information from real-time API
        try {
            Map<String, Object> destinationInfo = flightDataService.getAirportInfo(destinationCode);
            if (destinationInfo != null && !destinationInfo.containsKey("error")) {
                if (destinationInfo.containsKey("name")) {
                    destinationDetails.setName(destinationInfo.get("name").toString());
                }
                if (destinationInfo.containsKey("timezone")) {
                    destinationDetails.setTimezone(destinationInfo.get("timezone").toString());
                }
                // Terminal and gate would typically come from real-time flight status
                destinationDetails.setTerminal("TBD");
                destinationDetails.setGate("TBD");
            }
        } catch (Exception e) {
            // If API call fails, use default values
            destinationDetails.setName(flightSchedule.getFlight().getDestination().getDescription() + " Airport");
            destinationDetails.setTimezone("UTC"); // Default timezone
            destinationDetails.setTerminal("TBD");
            destinationDetails.setGate("TBD");
        }
        detailedResponse.setDestinationAirport(destinationDetails);
        
        // Set flight status
        DetailedFlightResponse.FlightStatus flightStatus = new DetailedFlightResponse.FlightStatus();
        flightStatus.setStatus("Scheduled"); // Default status
        
        // Try to get real-time flight status
        try {
            Map<String, Object> statusInfo = flightDataService.getFlightStatus(flightSchedule.getFlight().getFlightId());
            if (statusInfo != null && !statusInfo.containsKey("error")) {
                if (statusInfo.containsKey("status")) {
                    flightStatus.setStatus(statusInfo.get("status").toString());
                }
                if (statusInfo.containsKey("departureDelay")) {
                    flightStatus.setDepartureDelayMinutes((Integer) statusInfo.get("departureDelay"));
                }
                if (statusInfo.containsKey("arrivalDelay")) {
                    flightStatus.setArrivalDelayMinutes((Integer) statusInfo.get("arrivalDelay"));
                }
                // Set last updated timestamp
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                flightStatus.setLastUpdated(dateFormat.format(new Date()));
            }
        } catch (Exception e) {
            // If API call fails, use default values
            flightStatus.setDepartureDelayMinutes(0);
            flightStatus.setArrivalDelayMinutes(0);
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            flightStatus.setLastUpdated(dateFormat.format(new Date()));
        }
        detailedResponse.setStatus(flightStatus);
        
        // Set amenities (this would typically come from a database or API)
        List<String> amenities = List.of("Wi-Fi", "In-flight Entertainment", "Meal Service", "Power Outlets");
        detailedResponse.setAmenities(amenities);
        
        // Weather information would typically come from a weather API
        // For now, we'll set dummy values
        DetailedFlightResponse.WeatherInfo originWeather = new DetailedFlightResponse.WeatherInfo();
        originWeather.setCondition("Sunny");
        originWeather.setTemperature(25.0);
        originWeather.setTemperatureUnit("C");
        originWeather.setHumidity(60);
        originWeather.setWindSpeed(10.0);
        originWeather.setWindSpeedUnit("km/h");
        detailedResponse.setOriginWeather(originWeather);
        
        DetailedFlightResponse.WeatherInfo destinationWeather = new DetailedFlightResponse.WeatherInfo();
        destinationWeather.setCondition("Partly Cloudy");
        destinationWeather.setTemperature(22.0);
        destinationWeather.setTemperatureUnit("C");
        destinationWeather.setHumidity(70);
        destinationWeather.setWindSpeed(15.0);
        destinationWeather.setWindSpeedUnit("km/h");
        detailedResponse.setDestinationWeather(destinationWeather);
        
        return detailedResponse;
    }
    
    // Map FlightSchedule to FlightResponse
    private FlightResponse mapToFlightResponse(FlightSchedule flightSchedule) {
        FlightResponse response = new FlightResponse();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        
        // Basic flight information
        String flightId = flightSchedule.getFlight().getFlightId();
        response.setFlightId(flightId);
        response.setScheduleId(flightSchedule.getScheduleId());
        
        // Time and date information
        response.setStartingTime(flightSchedule.getStartingTime().toString());
        response.setStoppingTime(flightSchedule.getStoppingTime().toString());
        response.setStartingDate(dateFormat.format(flightSchedule.getStartingDate()));
        response.setStoppingDate(dateFormat.format(flightSchedule.getStoppingDate()));
        response.setDuration(flightSchedule.getFlight().getDuration().toString());
        
        // Get origin airport information
        String originCode = flightSchedule.getFlight().getOrigin().getAirportCode();
        response.setOrigin(originCode);
        
        // Try to get additional origin airport information from real-time API
        try {
            Map<String, Object> originInfo = flightDataService.getAirportInfo(originCode);
            if (originInfo != null && !originInfo.containsKey("error")) {
                response.setOriginCity(originInfo.containsKey("city") ? 
                        originInfo.get("city").toString() : 
                        flightSchedule.getFlight().getOrigin().getDescription());
                response.setOriginCountry(originInfo.containsKey("country") ? 
                        originInfo.get("country").toString() : 
                        flightSchedule.getFlight().getOrigin().getCountry());
            } else {
                // Fallback to database information
                response.setOriginCity(flightSchedule.getFlight().getOrigin().getDescription());
                response.setOriginCountry(flightSchedule.getFlight().getOrigin().getCountry());
            }
        } catch (Exception e) {
            // Fallback to database information
            response.setOriginCity(flightSchedule.getFlight().getOrigin().getDescription());
            response.setOriginCountry(flightSchedule.getFlight().getOrigin().getCountry());
        }
        
        // Get destination airport information
        String destinationCode = flightSchedule.getFlight().getDestination().getAirportCode();
        response.setDestination(destinationCode);
        
        // Try to get additional destination airport information from real-time API
        try {
            Map<String, Object> destinationInfo = flightDataService.getAirportInfo(destinationCode);
            if (destinationInfo != null && !destinationInfo.containsKey("error")) {
                response.setDestinationCity(destinationInfo.containsKey("city") ? 
                        destinationInfo.get("city").toString() : 
                        flightSchedule.getFlight().getDestination().getDescription());
                response.setDestinationCountry(destinationInfo.containsKey("country") ? 
                        destinationInfo.get("country").toString() : 
                        flightSchedule.getFlight().getDestination().getCountry());
            } else {
                // Fallback to database information
                response.setDestinationCity(flightSchedule.getFlight().getDestination().getDescription());
                response.setDestinationCountry(flightSchedule.getFlight().getDestination().getCountry());
            }
        } catch (Exception e) {
            // Fallback to database information
            response.setDestinationCity(flightSchedule.getFlight().getDestination().getDescription());
            response.setDestinationCountry(flightSchedule.getFlight().getDestination().getCountry());
        }
        
        // TODO: Uncomment when Aircraft is available
        // response.setAircraftModel(flightSchedule.getAircraft().getModel().getModelId());
        
        // Try to get real-time flight status
        try {
            Map<String, Object> flightStatus = flightDataService.getFlightStatus(flightId);
            if (flightStatus != null && !flightStatus.containsKey("error") && flightStatus.containsKey("status")) {
                response.setFlightStatus(flightStatus.get("status").toString());
                
                // If there are delays, we can add that information to the response
                if (flightStatus.containsKey("departureDelay") || flightStatus.containsKey("arrivalDelay")) {
                    // Handle delay information as needed
                }
            } else {
                // Fallback to default status
                response.setFlightStatus("Scheduled");
            }
        } catch (Exception e) {
            // Fallback to default status
            response.setFlightStatus("Scheduled");
        }
        
        // Set price and available seats - these would typically come from a pricing and inventory system
        // For now, we'll set dummy values
        response.setPrice(299.99); // Example price
        response.setAvailableSeats(50); // Example available seats
        
        return response;
    }
}