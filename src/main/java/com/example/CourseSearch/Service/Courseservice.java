package com.example.CourseSearch.Service;

import com.example.CourseSearch.Entity.Course;
import com.example.CourseSearch.Repository.Courserepo;
import com.example.CourseSearch.Repository.Domainrepo;
import com.example.CourseSearch.Repository.Eligibityrepo;
import com.example.CourseSearch.Repository.Organizatonrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class Courseservice {
    @Autowired
    Courserepo courserepo;
    @Autowired
    Domainrepo domainrepo;
    @Autowired
    Eligibityrepo eligibityrepo;
    @Autowired
    Organizatonrepo organizatonrepo;
    public List<Course> getcouresdata() {
        return courserepo.findAll();
    }

    public Course getcoursedatabyid(Long id) {
        return courserepo.findById(id).orElse(null);
    }

    public Course insertcoursedata(Course course) {
        return courserepo.save(course);
    }

    public Course updatrcoursedatabyid(Long id, Course course1) {
        Course c=courserepo.findById(id).orElse(null);
        c.setC_name(course1.getC_name());
        c.setC_duration(course1.getC_duration());
        c.setC_type(course1.getC_type());
        c.setC_description(course1.getC_description());
        c.setDomain(course1.getDomain());
        c.setEligibity(course1.getEligibity());
        c.setOrganization(course1.getOrganization());
        return courserepo.save(c);
    }

    public String deletecoursedatabyid(Long id) {
        courserepo.deleteById(id);
        return "data deleted successfully";
    }
}
