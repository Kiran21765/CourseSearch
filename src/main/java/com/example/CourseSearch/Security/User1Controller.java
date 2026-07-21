package com.example.CourseSearch.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class User1Controller {
    @Autowired
    User1Service user1Service;
    @PostMapping("/register")
    public Users1 register(@RequestBody Users1 users1){
        return user1Service.register(users1);
    }
    @PostMapping("/login")
    public String login(@RequestBody Users1 users1) {
        return user1Service.verfy(users1);
    }
}
