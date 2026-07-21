package com.example.CourseSearch.Controller;
import com.example.CourseSearch.Entity.Admin;
import com.example.CourseSearch.Service.Adminservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class Admincontroll {
    @Autowired
    Adminservice adminservice;
    @GetMapping("/afetch")
    public List<Admin>getadmindata(){
        return adminservice.getadmindata();
    }
    @GetMapping("/afetch/{id}")
    public Admin getadmindatabyid(@PathVariable Long id){
        return adminservice.getadmindatabyid(id);
    }
    @PostMapping("/ainsert")
    public Admin inseradmintdata(@RequestBody Admin admin){
        return adminservice.inseradmintdata(admin);
    }
    @PutMapping("/aupdate/{id}")
    public Admin updateuserdatabyid(@PathVariable Long id,@RequestBody Admin admin1){
        return adminservice.updateuserdatabyid(id,admin1);
    }
    @DeleteMapping("/adelete/{id}")
    public String deleteadmindatabyid(@PathVariable Long id){
        return adminservice.deleteadmindatabyid(id);
    }

}
