package com.OTPVerification.service;

import com.OTPVerification.model.LoginRequest;
import com.OTPVerification.model.Userz;
import com.OTPVerification.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {

    Map<String, String> otpMap=new HashMap<>();
    @Autowired
    private UserRepo userRepo;
    public List<Userz> getUsers() {
        return userRepo.findAll();
    }

    public String adduser(Userz user) {
        userRepo.save(user);
        return "User added successfully";
    }

    @Autowired
    EmailService emailService;
    public boolean sendOTP(LoginRequest req) {
        Userz user=userRepo.findByEmail(req.getEmail());
        if(user==null) {
            System.out.println("User not found");
            return false;
        }
        String otp= generateOtp();
        otpMap.put(user.getEmail(),otp);

        emailService.sendOtp(user.getEmail(),otp);
       System.out.println("Otp sent Successfully (:"+otp);
       return true;
    }


    public static String generateOtp(){
        return String.format("%04d", (int)(Math.random() * 10000));
    }

    public boolean verifyOTP(String email, String otp) {
        return otp.equals(otpMap.get(email));
    }
}
