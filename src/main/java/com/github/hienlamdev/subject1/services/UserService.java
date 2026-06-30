package com.github.hienlamdev.subject1.services;

import com.github.hienlamdev.subject1.models.User;
import com.github.hienlamdev.subject1.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    public List<User> findALlUsers(){
        return userRepository.findAll();
    }
    public User findUserById(long id){
        return userRepository.findById((int) id);
    }
}
