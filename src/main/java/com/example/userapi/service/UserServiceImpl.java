package com.example.userapi.service;

import com.example.userapi.entity.user;
import com.example.userapi.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository repository;

    public UserServiceImpl(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public user createUser(user user) {
        return repository.save(user);
    }
}



