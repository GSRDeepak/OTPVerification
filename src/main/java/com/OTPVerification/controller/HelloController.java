package com.OTPVerification.controller;

import com.OTPVerification.model.LoginRequest;
import com.OTPVerification.model.Userz;
import com.OTPVerification.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HelloController {
    @GetMapping("")
    public String greeting(){
        return "Hello";
    }

    @GetMapping("/login")
    public String login(){
        return "Provides form to ask user details";
    }

    @PostMapping("/signin")
    public String addUsers(@RequestBody Userz user){
        return userService.adduser(user);
    }

    @Autowired
    private UserService userService;
    @GetMapping("/getUsers")
    public List<Userz> getUsers(){
        return userService.getUsers();
    }



    @PostMapping("/sendOTP")
    public boolean sendOTP(@RequestBody LoginRequest req){
        return userService.sendOTP(req);
    }

    @PostMapping("/verifyOTP")
    public boolean verifyOTP(@RequestParam String email, @RequestParam String otp){
        return userService.verifyOTP(email,otp);
    }


}
