package com.project.userService.service.impl;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.project.userService.dao.UserDao;
import com.project.userService.entity.UserEntity;
import com.project.userService.exceptions.NoElementException;
import com.project.userService.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserDao userServiceDao;

    @Override
    public UserEntity saveUser(UserEntity entity) {


        userServiceDao.save(entity);

        return entity;

    }

    @Override
    public Iterable<UserEntity> getAllUsers() {

         return userServiceDao.findAll();

        
        
    
    }

    @Override
    public Optional<UserEntity> getUserById(Integer userId) {

        Optional<UserEntity> entity = userServiceDao.findById(userId);


        return Optional.of(entity.orElseThrow(() -> new NoElementException()));
    }

    @Override      
    public void deleteUserById(Integer userId) {
        userServiceDao.deleteById(userId);
    }

        @Override
        public UserEntity updateUserById(String userId) {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'updateUserById'");
        }

}