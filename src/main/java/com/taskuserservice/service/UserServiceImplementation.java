package com.taskuserservice.service;


import com.taskuserservice.exception.UserException;
import com.taskuserservice.repository.UserRepo;
import com.taskuserservice.taskSecurityConfig.JwtProvider;
import com.taskuserservice.userModel.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImplementation implements UserService {

    private final UserRepo userRepo;


    @Autowired
    public UserServiceImplementation(UserRepo userRepo) {
        this.userRepo = userRepo;

    }

    @Override
    public List<User> getAllUser() throws UserException {
        return userRepo.findAll();
    }

    @Override
    public User findUserProfileByJwt(String jwt) throws UserException {
        String email= JwtProvider.getEmailFromJwtToken(jwt);

        User user = userRepo.findByEmail(email);

        if(user==null) {
            throw new UserException("user not exist with email "+email);
        }
        return user;
    }

    @Override
    public User findUserByEmail(String email) throws UserException {
        return userRepo.findByEmail(email);
    }

    @Override
    public User findUserById(String userId) throws UserException {
        Optional<User> user = userRepo.findById(userId);
        if (user.isEmpty()) {
            throw new UserException("User not found"+ userId);
        }
        return user.get();
    }

    @Override
    public List<User> findAllUsers() {
        return userRepo.findAll();
    }
}
