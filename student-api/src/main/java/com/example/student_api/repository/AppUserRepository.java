package com.example.student_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.student_api.entity.AppUser;
import java.util.Optional;
public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByUsername(String username);
}
