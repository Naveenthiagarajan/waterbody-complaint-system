package com.waterbody.complaintsystem.service;

import org.springframework.stereotype.Service;

import com.waterbody.complaintsystem.entity.User;
import com.waterbody.complaintsystem.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User register(User user) {
        return userRepository.save(user);
    }
}