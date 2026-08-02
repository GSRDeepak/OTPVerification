package com.OTPVerification.service;

import com.OTPVerification.UserDetailsPrinciple;
import com.OTPVerification.model.Userz;
import com.OTPVerification.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService{

    @Autowired
    UserRepo userrepo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Userz user=userrepo.findByName(username);
        if(user==null){
            throw new UsernameNotFoundException("User not found");
        }
        //System.out.println(user.toString());
      return new UserDetailsPrinciple(user);
    }
}
