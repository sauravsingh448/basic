package com.security.basicauth.Service;

import com.security.basicauth.repositry.UserDetailsServiceRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDeatilsService implements org.springframework.security.core.userdetails.UserDetailsService {

    @Autowired
    private UserDetailsServiceRepo repository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        return repository.findByUsername(username).orElseThrow(()->
                new UsernameNotFoundException("User not found "));
    }


}
