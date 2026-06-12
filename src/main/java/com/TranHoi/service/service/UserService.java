package com.TranHoi.service.service;

import com.TranHoi.service.entity.User;
import com.TranHoi.service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    public User creatRequest(Object request){

    }
}
