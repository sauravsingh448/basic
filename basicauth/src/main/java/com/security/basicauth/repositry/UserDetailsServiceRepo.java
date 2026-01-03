package com.security.basicauth.repositry;


import com.security.basicauth.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserDetailsServiceRepo extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
