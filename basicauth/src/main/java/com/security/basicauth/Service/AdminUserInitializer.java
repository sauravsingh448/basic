package com.security.basicauth.Service;

import com.security.basicauth.entity.Role;
import com.security.basicauth.entity.User;
import com.security.basicauth.repositry.UserDetailsServiceRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;



@Component
public class AdminUserInitializer {


    public CommandLineRunner createAdminUserName(UserDetailsServiceRepo userDetailsServiceRepo, PasswordEncoder passwordEncoder){
        return args -> {
            if(userDetailsServiceRepo.findByUsername("saurav").isEmpty()){
                User admin = new User();
                admin.setUsername("saurav");
                admin.setPassword(passwordEncoder.encode("sau@123")); // Securely store password
                admin.setRole(String.valueOf(Role.ADMIN));

                userDetailsServiceRepo.save(admin);
                System.out.println("Default admin user created!");
            }
            if(userDetailsServiceRepo.findByUsername("saurav").isEmpty()){
                User admin = new User();
                admin.setUsername("user");
                admin.setPassword(passwordEncoder.encode("user@123")); // Securely store password
                admin.setRole(String.valueOf(Role.USER));

                userDetailsServiceRepo.save(admin);
                System.out.println("Default admin user created!");
            }
        };
    }
}
