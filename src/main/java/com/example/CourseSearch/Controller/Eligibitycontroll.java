package com.example.CourseSearch.Controller;

import com.example.CourseSearch.Entity.Eligibity;
import com.example.CourseSearch.Service.Eligibityservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/eligibity")
public class Eligibitycontroll {
    @Autowired
    Eligibityservice eligibityservice;
    @GetMapping("/efetch")
    public List<Eligibity> geteligdata(){
        return eligibityservice.geteligdata();
    }
    @GetMapping("/efetch/{id}")
    public Eligibity geteligdatabyid(@PathVariable Long id){
        return eligibityservice.geteligdatabyid(id);
    }
    @PostMapping("/einsert")
    public Eligibity insertelgdata(@RequestBody Eligibity eligibity){
        return eligibityservice.insertelgdata(eligibity);
    }
    @PutMapping("/eupdate/{id}")
    public Eligibity updateeligdatabyid(@PathVariable Long id,@RequestBody Eligibity eligibity1){
        return eligibityservice.updateeligdatabyid(id,eligibity1);
    }
    @DeleteMapping("/edelete/{id}")
    public String deleteeliddatabyid(@PathVariable Long id){
        return eligibityservice.deleteeliddatabyid(id);
    }
}
