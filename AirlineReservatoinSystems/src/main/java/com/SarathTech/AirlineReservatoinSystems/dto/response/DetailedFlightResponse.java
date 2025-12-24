package com.SarathTech.AirlineReservatoinSystems.dto.response;

import java.util.List;

/**
 * Detailed flight response DTO that includes comprehensive flight information
 * including real-time data from external flight APIs
 */
public class DetailedFlightResponse {
    private FlightResponse flightInfo;
    private AirportDetails originAirport;
    private AirportDetails destinationAirport;
    private FlightStatus status;
    private List<String> amenities;
    private WeatherInfo originWeather;
    private WeatherInfo destinationWeather;
    
    // Nested classes for structured data
    
    public static class AirportDetails {
        private String code;
        private String name;
        private String city;
        private String country;
        private String terminal;
        private String gate;
        private String timezone;
        
        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }
        public String getCountry() { return country; }
        public void setCountry(String country) { this.country = country; }
        public String getTerminal() { return terminal; }
        public void setTerminal(String terminal) { this.terminal = terminal; }
        public String getGate() { return gate; }
        public void setGate(String gate) { this.gate = gate; }
        public String getTimezone() { return timezone; }
        public void setTimezone(String timezone) { this.timezone = timezone; }
    }
    
    public static class FlightStatus {
        private String status; // scheduled, active, landed, cancelled, etc.
        private Integer departureDelayMinutes;
        private Integer arrivalDelayMinutes;
        private String lastUpdated;
        
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public Integer getDepartureDelayMinutes() { return departureDelayMinutes; }
        public void setDepartureDelayMinutes(Integer departureDelayMinutes) { this.departureDelayMinutes = departureDelayMinutes; }
        public Integer getArrivalDelayMinutes() { return arrivalDelayMinutes; }
        public void setArrivalDelayMinutes(Integer arrivalDelayMinutes) { this.arrivalDelayMinutes = arrivalDelayMinutes; }
        public String getLastUpdated() { return lastUpdated; }
        public void setLastUpdated(String lastUpdated) { this.lastUpdated = lastUpdated; }
    }
    
    public static class WeatherInfo {
        private String condition; // clear, cloudy, rainy, etc.
        private Double temperature;
        private String temperatureUnit; // C or F
        private Integer humidity;
        private Double windSpeed;
        private String windSpeedUnit; // km/h or mph
        
        public String getCondition() { return condition; }
        public void setCondition(String condition) { this.condition = condition; }
        public Double getTemperature() { return temperature; }
        public void setTemperature(Double temperature) { this.temperature = temperature; }
        public String getTemperatureUnit() { return temperatureUnit; }
        public void setTemperatureUnit(String temperatureUnit) { this.temperatureUnit = temperatureUnit; }
        public Integer getHumidity() { return humidity; }
        public void setHumidity(Integer humidity) { this.humidity = humidity; }
        public Double getWindSpeed() { return windSpeed; }
        public void setWindSpeed(Double windSpeed) { this.windSpeed = windSpeed; }
        public String getWindSpeedUnit() { return windSpeedUnit; }
        public void setWindSpeedUnit(String windSpeedUnit) { this.windSpeedUnit = windSpeedUnit; }
    }
    
    // Getters and setters for main class
    
    public FlightResponse getFlightInfo() { return flightInfo; }
    public void setFlightInfo(FlightResponse flightInfo) { this.flightInfo = flightInfo; }
    public AirportDetails getOriginAirport() { return originAirport; }
    public void setOriginAirport(AirportDetails originAirport) { this.originAirport = originAirport; }
    public AirportDetails getDestinationAirport() { return destinationAirport; }
    public void setDestinationAirport(AirportDetails destinationAirport) { this.destinationAirport = destinationAirport; }
    public FlightStatus getStatus() { return status; }
    public void setStatus(FlightStatus status) { this.status = status; }
    public List<String> getAmenities() { return amenities; }
    public void setAmenities(List<String> amenities) { this.amenities = amenities; }
    public WeatherInfo getOriginWeather() { return originWeather; }
    public void setOriginWeather(WeatherInfo originWeather) { this.originWeather = originWeather; }
    public WeatherInfo getDestinationWeather() { return destinationWeather; }
    public void setDestinationWeather(WeatherInfo destinationWeather) { this.destinationWeather = destinationWeather; }
}