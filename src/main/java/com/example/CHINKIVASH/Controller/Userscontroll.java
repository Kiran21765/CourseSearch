package com.example.CHINKIVASH.Controller;

import com.example.CHINKIVASH.Entity.Users;
import com.example.CHINKIVASH.Service.Userservice;
import org.springframework.beans.factory.annotation.Autowired;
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
    @PutMapping ("/uupdate/{id}")
    public Users updateuserdatabyid(@PathVariable Long id,@RequestBody Users users){
        return userservice. updateuserdatabyid(id,users);
    }
    @DeleteMapping("/udelete/{id}")
    public String deletedatabyid(@PathVariable Long id){
        return userservice.deletedatabyid(id);
    }
}
