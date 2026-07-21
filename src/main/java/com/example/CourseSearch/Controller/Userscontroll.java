package com.example.CourseSearch.Controller;

import com.example.CourseSearch.Entity.Users;
import com.example.CourseSearch.Service.Userservice;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class Userscontroll {
    @Autowired
    private Userservice userservice;
    @GetMapping("/ufetch")
    public List<Users> getuserdata(){
        return userservice.getuserdata();
    }
    @GetMapping("/ufetch/{id}")
    public Users getuserdatabyid(@PathVariable Long id){
        return userservice.getuserdatabyid(id);
    }
    @PostMapping("/uinsert")
    public Users insertuserdata(@RequestBody Users users){
        return userservice. insertuserdata(users);
    }
    @GetMapping("/csrf")
    public CsrfToken getToken(HttpServletRequest http){
        return (CsrfToken) http.getAttribute("_csrf");
    }
    @PutMapping ("/uupdate/{id}")
    public Users updateuserdatabyid(@PathVariable Long id,@RequestBody Users users){
        return userservice. updateuserdatabyid(id,users);
    }
    @DeleteMapping("/udelete/{id}")
    public String deletedatabyid(@PathVariable Long id){
        return userservice.deletedatabyid(id);
    }
}
