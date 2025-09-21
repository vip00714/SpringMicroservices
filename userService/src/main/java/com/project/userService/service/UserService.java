package com.project.userService.service;

import java.util.List;
import java.util.Optional;

import com.project.userService.entity.UserEntity;

public interface UserService {

    public UserEntity saveUser(UserEntity entity);   // save user entity

    public Iterable<UserEntity> getAllUsers();           // get all user entities

    public Optional<UserEntity> getUserById(Integer userId);   // fetch a user by Id

    public void deleteUserById(Integer userId); // delete a user by Id 

    public UserEntity updateUserById(String userId); // update a user by Id

}
