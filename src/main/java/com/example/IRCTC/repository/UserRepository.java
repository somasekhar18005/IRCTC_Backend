package com.example.IRCTC.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.IRCTC.model.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

}
