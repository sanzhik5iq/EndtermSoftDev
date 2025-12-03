package com.example.prototype.repository;

import com.example.prototype.models.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRep extends JpaRepository<UserModel, Long> {
    UserModel findByEmail(String username);
}