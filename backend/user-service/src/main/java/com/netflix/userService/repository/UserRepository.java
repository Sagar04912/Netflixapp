package com.netflix.userService.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.netflix.userService.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
