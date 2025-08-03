package com.exercise.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exercise.entities.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
