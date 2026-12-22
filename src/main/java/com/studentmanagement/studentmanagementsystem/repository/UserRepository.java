package com.studentmanagement.studentmanagementsystem.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studentmanagement.studentmanagementsystem.entity.User;
public interface UserRepository extends JpaRepository<User,Integer> {
    Optional<User> findByUsername(String username);

}
