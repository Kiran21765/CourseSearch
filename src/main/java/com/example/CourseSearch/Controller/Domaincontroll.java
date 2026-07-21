package com.example.CourseSearch.Controller;

import com.example.CourseSearch.Entity.Domain;
import com.example.CourseSearch.Service.Domainservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/domain")
public class Domaincontroll {
    @Autowired
    Domainservice domainservice;
    @GetMapping("/dfetch")
    public List<Domain> getdomaindata(){
        return domainservice.getdomaindata();
    }
    @GetMapping("/dfetch/{id}")
    public Domain getdomaindatabyid(@PathVariable Long id){
        return domainservice.getdomaindatabyid(id);
    }
    @PostMapping("/dinsert")
    public Domain insertdomindata(@RequestBody Domain domain){
        return domainservice.insertdomindata(domain);
    }
    @PutMapping("/dupdate/{id}")
    public Domain updatedomaindatabyid(@PathVariable Long id,@RequestBody Domain domain1){
        return domainservice.updatedomaindatabyid(id,domain1);
    }
    @DeleteMapping("/ddelete/{id}")
    public String deletedatabyid(@PathVariable Long id){
        return domainservice.deletedatabyid(id);
    }
}
