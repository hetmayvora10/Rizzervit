package com.cmpt276.cinepass.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.cmpt276.cinepass.controllers.*;
import com.cmpt276.cinepass.models.*;

@Service
public class UserService {

    @Autowired 
    private UserRepository userRepo ;

    // here 12 is the strength of the encryption
    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public void registerUserToDB(User user){
        System.out.println("in registerUserToDB");
        user.setPassword(encoder.encode(user.getPassword()));
        userRepo.save(user);

        // first it will set the password to the encrypted password
        // then it will save the user to the database
    }

    public boolean checkIfCorrectPassword(String rawPassword, String encodedPassword){
        System.out.println("rawPassword: " + rawPassword);
        System.out.println("encodedPassword: " + encodedPassword);
        return encoder.matches(rawPassword, encodedPassword);
    }

}
