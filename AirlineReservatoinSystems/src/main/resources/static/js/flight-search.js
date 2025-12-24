/**
 * Flight Search JavaScript
 * Handles flight search functionality and displaying real-time flight data
 */

// DOM elements
const searchForm = document.getElementById('flight-search-form');
const resultsContainer = document.getElementById('flight-results');
const loadingIndicator = document.getElementById('loading-indicator');
const errorMessage = document.getElementById('error-message');

// Event listeners
document.addEventListener('DOMContentLoaded', () => {
    if (searchForm) {
        searchForm.addEventListener('submit', handleFlightSearch);
    }

    // Add event delegation for flight details buttons that will be created dynamically
    if (resultsContainer) {
        resultsContainer.addEventListener('click', (e) => {
            if (e.target && e.target.classList.contains('view-details-btn')) {
                const scheduleId = e.target.getAttribute('data-schedule-id');
                if (scheduleId) {
                    fetchFlightDetails(scheduleId);
                }
            }
        });
    }
});

/**
 * Handle flight search form submission
 * @param {Event} e - Form submit event
 */
async function handleFlightSearch(e) {
    e.preventDefault();
    
    // Show loading indicator
    showLoading(true);
    hideError();
    
    // Get form data
    const fromAirport = document.getElementById('from-airport').value.trim();
    const toAirport = document.getElementById('to-airport').value.trim();
    const bookingDate = document.getElementById('booking-date').value;
    
    // Validate inputs
    if (!fromAirport || !toAirport || !bookingDate) {
        showError('Please fill in all fields');
        showLoading(false);
        return;
    }
    
    // Prepare request data
    const searchData = {
        fromAirport: fromAirport,
        toAirport: toAirport,
        bookingDate: bookingDate
    };
    
    try {
        // Send search request to API
        const response = await fetch('/api/flights/search', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Accept': 'application/json'
            },
            body: JSON.stringify(searchData)
        });
        
        if (!response.ok) {
            throw new Error(`Error: ${response.status} ${response.statusText}`);
        }
        
        const flights = await response.json();
        displayFlightResults(flights);
    } catch (error) {
        console.error('Flight search error:', error);
        showError('Failed to search flights. Please try again later.');
    } finally {
        showLoading(false);
    }
}

/**
 * Display flight search results
 * @param {Array} flights - Array of flight objects
 */
function displayFlightResults(flights) {
    // Clear previous results
    resultsContainer.innerHTML = '';
    
    if (!flights || flights.length === 0) {
        resultsContainer.innerHTML = '<div class="no-results">No flights found for your search criteria.</div>';
        return;
    }
    
    // Create results table
    const table = document.createElement('table');
    table.className = 'flights-table';
    
    // Create table header
    const thead = document.createElement('thead');
    thead.innerHTML = `
        <tr>
            <th>Flight</th>
            <th>From</th>
            <th>To</th>
            <th>Departure</th>
            <th>Arrival</th>
            <th>Duration</th>
            <th>Status</th>
            <th>Price</th>
            <th>Seats</th>
            <th>Actions</th>
        </tr>
    `;
    table.appendChild(thead);
    
    // Create table body
    const tbody = document.createElement('tbody');
    
    // Add flight rows
    flights.forEach(flight => {
        const row = document.createElement('tr');
        
        // Set row class based on flight status
        if (flight.flightStatus === 'Delayed') {
            row.className = 'flight-delayed';
        } else if (flight.flightStatus === 'Cancelled') {
            row.className = 'flight-cancelled';
        }
        
        row.innerHTML = `
            <td>${flight.flightId}</td>
            <td>
                <div class="airport-code">${flight.origin}</div>
                <div class="airport-city">${flight.originCity || ''}</div>
            </td>
            <td>
                <div class="airport-code">${flight.destination}</div>
                <div class="airport-city">${flight.destinationCity || ''}</div>
            </td>
            <td>
                <div class="flight-date">${flight.startingDate || ''}</div>
                <div class="flight-time">${flight.startingTime}</div>
            </td>
            <td>
                <div class="flight-date">${flight.stoppingDate || ''}</div>
                <div class="flight-time">${flight.stoppingTime}</div>
            </td>
            <td>${flight.duration || 'N/A'}</td>
            <td>
                <span class="flight-status status-${flight.flightStatus?.toLowerCase() || 'unknown'}">
                    ${flight.flightStatus || 'Unknown'}
                </span>
            </td>
            <td>$${flight.price?.toFixed(2) || 'N/A'}</td>
            <td>${flight.availableSeats || 'N/A'}</td>
            <td>
                <button class="view-details-btn" data-schedule-id="${flight.scheduleId}">Details</button>
                <button class="book-flight-btn" data-schedule-id="${flight.scheduleId}">Book</button>
            </td>
        `;
        
        tbody.appendChild(row);
    });
    
    table.appendChild(tbody);
    resultsContainer.appendChild(table);
}

/**
 * Fetch detailed flight information
 * @param {string} scheduleId - Flight schedule ID
 */
async function fetchFlightDetails(scheduleId) {
    showLoading(true);
    hideError();
    
    try {
        const response = await fetch(`/api/flights/details/${scheduleId}`, {
            method: 'GET',
            headers: {
                'Accept': 'application/json'
            }
        });
        
        if (!response.ok) {
            throw new Error(`Error: ${response.status} ${response.statusText}`);
        }
        
        const flightDetails = await response.json();
        displayFlightDetails(flightDetails);
    } catch (error) {
        console.error('Flight details error:', error);
        showError('Failed to fetch flight details. Please try again later.');
    } finally {
        showLoading(false);
    }
}

/**
 * Display detailed flight information in a modal
 * @param {Object} details - Flight details object
 */
function displayFlightDetails(details) {
    // Create modal container if it doesn't exist
    let modal = document.getElementById('flight-details-modal');
    if (!modal) {
        modal = document.createElement('div');
        modal.id = 'flight-details-modal';
        modal.className = 'modal';
        document.body.appendChild(modal);
    }
    
    // Format flight details
    const flightInfo = details.flightInfo;
    const originAirport = details.originAirport;
    const destinationAirport = details.destinationAirport;
    const status = details.status;
    const amenities = details.amenities;
    const originWeather = details.originWeather;
    const destinationWeather = details.destinationWeather;
    
    // Create modal content
    modal.innerHTML = `
        <div class="modal-content">
            <span class="close-modal">&times;</span>
            
            <h2>Flight ${flightInfo.flightId} Details</h2>
            
            <div class="flight-route">
                <div class="origin">
                    <div class="airport-code">${flightInfo.origin}</div>
                    <div class="airport-name">${originAirport.name || ''}</div>
                    <div class="airport-city">${flightInfo.originCity || ''}, ${flightInfo.originCountry || ''}</div>
                    <div class="terminal-gate">Terminal: ${originAirport.terminal || 'N/A'}, Gate: ${originAirport.gate || 'N/A'}</div>
                    <div class="weather">
                        <h4>Weather</h4>
                        <div>${originWeather.condition || 'N/A'}</div>
                        <div>${originWeather.temperature || 'N/A'}${originWeather.temperatureUnit || ''}</div>
                        <div>Humidity: ${originWeather.humidity || 'N/A'}%</div>
                        <div>Wind: ${originWeather.windSpeed || 'N/A'} ${originWeather.windSpeedUnit || ''}</div>
                    </div>
                </div>
                
                <div class="flight-info">
                    <div class="flight-times">
                        <div class="departure">
                            <div class="date">${flightInfo.startingDate || ''}</div>
                            <div class="time">${flightInfo.startingTime || ''}</div>
                        </div>
                        <div class="flight-duration">${flightInfo.duration || 'N/A'}</div>
                        <div class="arrival">
                            <div class="date">${flightInfo.stoppingDate || ''}</div>
                            <div class="time">${flightInfo.stoppingTime || ''}</div>
                        </div>
                    </div>
                    
                    <div class="status-info">
                        <div class="status-label">Status:</div>
                        <div class="status-value status-${status.status?.toLowerCase() || 'unknown'}">${status.status || 'Unknown'}</div>
                        <div class="delay-info">
                            ${status.departureDelayMinutes > 0 ? `Departure Delay: ${status.departureDelayMinutes} min` : ''}
                            ${status.arrivalDelayMinutes > 0 ? `Arrival Delay: ${status.arrivalDelayMinutes} min` : ''}
                        </div>
                        <div class="last-updated">Last Updated: ${status.lastUpdated || 'N/A'}</div>
                    </div>
                </div>
                
                <div class="destination">
                    <div class="airport-code">${flightInfo.destination}</div>
                    <div class="airport-name">${destinationAirport.name || ''}</div>
                    <div class="airport-city">${flightInfo.destinationCity || ''}, ${flightInfo.destinationCountry || ''}</div>
                    <div class="terminal-gate">Terminal: ${destinationAirport.terminal || 'N/A'}, Gate: ${destinationAirport.gate || 'N/A'}</div>
                    <div class="weather">
                        <h4>Weather</h4>
                        <div>${destinationWeather.condition || 'N/A'}</div>
                        <div>${destinationWeather.temperature || 'N/A'}${destinationWeather.temperatureUnit || ''}</div>
                        <div>Humidity: ${destinationWeather.humidity || 'N/A'}%</div>
                        <div>Wind: ${destinationWeather.windSpeed || 'N/A'} ${destinationWeather.windSpeedUnit || ''}</div>
                    </div>
                </div>
            </div>
            
            <div class="flight-details-section">
                <h3>Flight Amenities</h3>
                <ul class="amenities-list">
                    ${amenities.map(amenity => `<li>${amenity}</li>`).join('')}
                </ul>
            </div>
            
            <div class="flight-details-section">
                <h3>Booking Information</h3>
                <div class="booking-info">
                    <div>Price: $${flightInfo.price?.toFixed(2) || 'N/A'}</div>
                    <div>Available Seats: ${flightInfo.availableSeats || 'N/A'}</div>
                </div>
                <button class="book-now-btn" data-schedule-id="${flightInfo.scheduleId}">Book Now</button>
            </div>
        </div>
    `;
    
    // Show modal
    modal.style.display = 'block';
    
    // Add event listener to close modal
    const closeBtn = modal.querySelector('.close-modal');
    closeBtn.addEventListener('click', () => {
        modal.style.display = 'none';
    });
    
    // Close modal when clicking outside of it
    window.addEventListener('click', (e) => {
        if (e.target === modal) {
            modal.style.display = 'none';
        }
    });
    
    // Add event listener for booking button
    const bookNowBtn = modal.querySelector('.book-now-btn');
    bookNowBtn.addEventListener('click', () => {
        const scheduleId = bookNowBtn.getAttribute('data-schedule-id');
        if (scheduleId) {
            window.location.href = `/booking/new?scheduleId=${scheduleId}`;
        }
    });
}

/**
 * Show or hide loading indicator
 * @param {boolean} show - Whether to show or hide the loading indicator
 */
function showLoading(show) {
    if (loadingIndicator) {
        loadingIndicator.style.display = show ? 'block' : 'none';
    }
}

/**
 * Show error message
 * @param {string} message - Error message to display
 */
function showError(message) {
    if (errorMessage) {
        errorMessage.textContent = message;
        errorMessage.style.display = 'block';
    }
}

/**
 * Hide error message
 */
function hideError() {
    if (errorMessage) {
        errorMessage.style.display = 'none';
    }
}