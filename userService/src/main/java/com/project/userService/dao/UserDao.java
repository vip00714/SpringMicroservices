package com.project.userService.dao;

import org.springframework.data.repository.CrudRepository;  // it provides minimal functionality.

// import org.springframework.data.jpa.repository.JpaRepository;  // it provides minimal functionality.


 import com.project.userService.entity.UserEntity;

// why interface is implemented instead of class directly.
// wht is extends and difference from implements.
// wht difference is between CrudRepository and JpaRepository.

public interface UserDao extends CrudRepository<UserEntity, Integer> {

}
