package com.example.CourseSearch.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class User1Service {
    @Autowired
    Users1repo users1repo;
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    JWTService jwtService;

    //AuthenticationManager authenticationManager;
    private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);
    public Users1 register(Users1 users1) {
        users1.setPassword(encoder.encode(users1.getPassword()));
        return users1repo.save(users1);
    }

    public String verfy(Users1 users1) {
        Authentication authentication = authenticationManager.authenticate
                (new UsernamePasswordAuthenticationToken(users1.getName(), users1.getPassword()));
        if (authentication.isAuthenticated()) {
            return jwtService.getToken(users1.getName());
        }else {
            return "fail";
        }
    }
}

