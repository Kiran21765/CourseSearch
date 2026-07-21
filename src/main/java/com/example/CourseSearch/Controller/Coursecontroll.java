package com.example.CourseSearch.Controller;

import com.example.CourseSearch.Entity.Course;
import com.example.CourseSearch.Service.Courseservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/course")
public class Coursecontroll {
    @Autowired
    Courseservice courseservice;
    @RequestMapping("/cfetch")
    public List<Course> getcouresdata(){
        return courseservice.getcouresdata();
    }
    @RequestMapping("/cfetch/{id}")
    public Course getcoursedatabyid(@PathVariable Long id){
        return courseservice.getcoursedatabyid(id);
    }
    @PostMapping("/cinsert")
    public Course insertcoursedata(@RequestBody Course course){
        return courseservice.insertcoursedata(course);
    }
    @PutMapping("/cupdate/{id}")
    public Course updatrcoursedatabyid(@PathVariable Long id,@RequestBody Course course1){
        return courseservice.updatrcoursedatabyid(id,course1);
    }
    @DeleteMapping("/cdelete/{id}")
    public String deletecoursedatabyid(@PathVariable Long id){
        return courseservice.deletecoursedatabyid(id);
    }
}
