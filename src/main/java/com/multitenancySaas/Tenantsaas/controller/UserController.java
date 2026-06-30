package com.multitenancySaas.Tenantsaas.controller;

import com.multitenancySaas.Tenantsaas.entity.UserEntity;
import com.multitenancySaas.Tenantsaas.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api")
@RestController
public class UserController {

    @Autowired
    private UserRepo userRepo;

    @PostMapping("add-user")
    public String addUser(@RequestBody UserEntity user) {
        userRepo.save(user);
        return "Added Sucessfully";
    }

    @GetMapping("all-user")
    public List<UserEntity> getUser(){
        return userRepo.findAll();
    }
}
