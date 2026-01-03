package com.security.basicauth.config;

import com.security.basicauth.Service.CustomUserDeatilsService;
import com.security.basicauth.filter.JwtAuthFilter;
import com.security.basicauth.repositry.UserDetailsServiceRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private CustomUserDeatilsService customUserDeatilsService;
    private final UserDetailsServiceRepo userDetailsService;

    public SecurityConfig(UserDetailsServiceRepo userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    // Basic authenticated

    @Autowired
    private JwtAuthFilter authFilter;

    @Bean
   public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        http
                .authorizeHttpRequests(auth ->
                        auth.requestMatchers("/authentication").permitAll()
                                .anyRequest().authenticated()
                );
        http.addFilterBefore(authFilter, UsernamePasswordAuthenticationFilter.class);  // this line of the code for JWT
        return http.build();
   }

   @Bean
   public UserDetailsService userDetailsService(){
        return new CustomUserDeatilsService();
   }

   @Bean
   public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
   }

   @Bean
    public AuthenticationManager authenticationManager(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder){
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
        daoAuthenticationProvider.setUserDetailsService(userDetailsService);
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder);
        return new ProviderManager(daoAuthenticationProvider);
    }


}










