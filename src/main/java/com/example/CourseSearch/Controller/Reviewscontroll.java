package com.example.CourseSearch.Controller;

import com.example.CourseSearch.Entity.Reviews;
import com.example.CourseSearch.Service.Reviewservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/review")
public class Reviewscontroll {

    @Autowired
     Reviewservice reviewservice;
    @GetMapping("/rfetch")
    public List<Reviews> getreviewdata() {
        return reviewservice.getreviewdata();
    }
    @GetMapping("/rfetch/{id}")
    public Reviews getreviewdatabyid(@PathVariable Long id) {
        return reviewservice.getreviewdatabyid(id);
    }

    @PostMapping("/rinsert")
    public Reviews insertreviewdata(@RequestBody Reviews reviews) {
        return reviewservice.insertreviewdata(reviews);
    }
    @PutMapping("/rupdate/{id}")
    public Reviews updatereviewdatabyid(@PathVariable Long id, @RequestBody Reviews reviews) {
        return reviewservice.updatereviewdatabyid(id, reviews);
    }
    @DeleteMapping("/rdelete/{id}")
    public String deletereviewdatabyid(@PathVariable Long id) {
        return reviewservice.deletereviewdatabyid(id);
    }
}