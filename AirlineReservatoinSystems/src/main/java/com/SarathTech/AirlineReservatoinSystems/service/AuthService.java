package com.SarathTech.AirlineReservatoinSystems.service;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.SarathTech.AirlineReservatoinSystems.dto.request.LoginRequest;
import com.SarathTech.AirlineReservatoinSystems.dto.request.SignupRequest;
import com.SarathTech.AirlineReservatoinSystems.dto.response.JwtResponse;
import com.SarathTech.AirlineReservatoinSystems.dto.response.MessageResponse;
import com.SarathTech.AirlineReservatoinSystems.model.Passenger;
import com.SarathTech.AirlineReservatoinSystems.model.RegisteredUser;
import com.SarathTech.AirlineReservatoinSystems.repository.PassengerRepository;
import com.SarathTech.AirlineReservatoinSystems.repository.RegisteredUserRepository;
import com.SarathTech.AirlineReservatoinSystems.security.jwt.JwtUtils;
import com.SarathTech.AirlineReservatoinSystems.security.services.UserDetailsImpl;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private PassengerRepository passengerRepository;

    @Autowired
    private RegisteredUserRepository userRepository;

    public Object authenticateUser(LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(), loginRequest.getPassword()));

            SecurityContextHolder.getContext().setAuthentication(authentication);
            String jwt = jwtUtils.generateJwtToken(authentication);

            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
            String role = userDetails.getRole();

            return new JwtResponse(jwt, userDetails.getId(), userDetails.getUsername(), role);
        } catch (BadCredentialsException e) {
            return new MessageResponse("Invalid username or password. Please enter correct username or password.");
        }
    }

    @Transactional
    public MessageResponse registerUser(SignupRequest signUpRequest) {
        if (userRepository.existsByUsername(signUpRequest.getUsername())) {
            return new MessageResponse("Error: Username is already taken!");
        }

        // Create new Passenger
        Passenger passenger = new Passenger();
        passenger.setFirstName(signUpRequest.getFirstName());
        passenger.setLastName(signUpRequest.getLastName());
        passenger.setPassportNumber(signUpRequest.getPassportNumber());
        passenger.setBirthday(signUpRequest.getBirthday());
        
        // Save passenger first to get generated ID
        passengerRepository.save(passenger);

        // Create new RegisteredUser
        RegisteredUser user = new RegisteredUser();
        user.setPassenger(passenger); // This sets the relationship for @MapsId
        user.setNumOfTimesBooked(0);
        user.setGender(signUpRequest.getGender());
        user.setPhoneNumber(Long.parseLong(signUpRequest.getPhoneNumber()));
        user.setAddress(signUpRequest.getAddress());
        user.setCity(signUpRequest.getCity());
        user.setCountry(signUpRequest.getCountry());
        user.setUsername(signUpRequest.getUsername());
        user.setPassword(encoder.encode(signUpRequest.getPassword()));
        user.setPostalCode(signUpRequest.getPostalCode());
        user.setTypeId("01"); // Default role or type

        // Save RegisteredUser - JPA will use passenger's ID via @MapsId
        userRepository.save(user);

        return new MessageResponse("User registered successfully!");
    }
}
