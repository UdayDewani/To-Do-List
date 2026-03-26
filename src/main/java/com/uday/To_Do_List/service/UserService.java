package com.uday.To_Do_List.service;


import com.uday.To_Do_List.dto.UserRequest;
import com.uday.To_Do_List.dto.UserResponse;
import com.uday.To_Do_List.model.User;
import com.uday.To_Do_List.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {

    @Autowired
    UserRepo repo;

    public UserResponse getUser(UUID id){
        User user = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));

        UserResponse res = new UserResponse();
        res.setId(user.getId());
        res.setName(user.getName());
        res.setEmail(user.getEmail());
        return res;
    }

    public UserResponse saveUser(UserRequest request) {
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setName(request.getName());

        User saved = repo.save(user);

        UserResponse res = new UserResponse();
        res.setEmail(saved.getEmail());
        res.setName(saved.getName());
        res.setId(saved.getId());
        return res;
    }

    public void deleteUser(UUID id) {
        repo.deleteById(id);
    }

    public UserResponse updateUser(UUID id, UserRequest request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        User saved = repo.save(user);

        UserResponse res = new UserResponse();
        res.setId(saved.getId());
        res.setEmail(saved.getEmail());
        res.setName(saved.getName());
        res.setId(saved.getId());
        return res;

    }
}
