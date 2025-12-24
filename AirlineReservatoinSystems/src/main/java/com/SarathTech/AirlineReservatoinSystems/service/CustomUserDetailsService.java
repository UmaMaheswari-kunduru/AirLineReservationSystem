package com.SarathTech.AirlineReservatoinSystems.service;

import com.SarathTech.AirlineReservatoinSystems.model.RegisteredUser;
import com.SarathTech.AirlineReservatoinSystems.repository.RegisteredUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private RegisteredUserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        RegisteredUser user = userRepository.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("Username does not exist. Please register first."));

        return com.SarathTech.AirlineReservatoinSystems.security.services.UserDetailsImpl.build(user);
    }
}
