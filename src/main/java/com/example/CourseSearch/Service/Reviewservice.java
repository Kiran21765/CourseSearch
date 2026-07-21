package com.example.CourseSearch.Service;

import com.example.CourseSearch.Entity.Reviews;
import com.example.CourseSearch.Repository.Reviewrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Reviewservice {

    @Autowired
    private Reviewrepo reviewsrepo;

    public List<Reviews> getreviewdata() {
        return reviewsrepo.findAll();
    }

    public Reviews getreviewdatabyid(Long id) {
        return reviewsrepo.findById(id).orElse(null);
    }
    public Reviews insertreviewdata(Reviews reviews) {
        return reviewsrepo.save(reviews);
    }
    public Reviews updatereviewdatabyid(Long id, Reviews reviews) {
        Reviews r = reviewsrepo.findById(id).orElse(null);
        r.setR_rating(reviews.getR_rating());
        r.setR_comment(reviews.getR_comment());
        r.setUsers(reviews.getUsers());
        r.setCourse(reviews.getCourse());
        return reviewsrepo.save(r);
    }
    public String deletereviewdatabyid(Long id) {
        reviewsrepo.deleteById(id);
        return "Reviewdata is deleted successfully";
    }
}