package com.security.basicauth.filter;

import com.security.basicauth.Service.CustomUserDeatilsService;
import com.security.basicauth.Util.JWTutil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    @Autowired
    private JWTutil jwTutil;

    @Autowired
    private CustomUserDeatilsService customUserDeatilsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader("Áuthorization");
        // this logic work on the Bearer token check have ro not
        String token = null;
        String username = null;
        if(authHeader!= null && authHeader.startsWith("Bearer ")){
            token = authHeader.substring(7);
            username = jwTutil.extractUsername(token);
        }
        if(username != null && SecurityContextHolder.getContext().getAuthentication() == null){
            // fetch user by username because check preset this token in database or not
            UserDetails userDetails = customUserDeatilsService.loadUserByUsername(username);// load data

            // TODO Validate Token so need the user Details
           if(jwTutil.validateToken(username, userDetails, token)){
              UsernamePasswordAuthenticationToken authToken =  new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
              authToken.setDetails((new WebAuthenticationDetailsSource().buildDetails(request)));
              SecurityContextHolder.getContext().setAuthentication(authToken);
           }
        }

        // just call the next filter
        filterChain.doFilter(request,response);
    }
}
