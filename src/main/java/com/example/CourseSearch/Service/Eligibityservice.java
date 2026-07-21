package com.example.CourseSearch.Service;

import com.example.CourseSearch.Entity.Eligibity;
import com.example.CourseSearch.Repository.Eligibityrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class Eligibityservice {
    @Autowired
    Eligibityrepo eligibityrepo;
    public List<Eligibity> geteligdata() {
        return eligibityrepo.findAll();
    }

    public Eligibity geteligdatabyid(Long id) {
        return eligibityrepo.findById(id).orElse(null);
    }

    public Eligibity insertelgdata(Eligibity eligibity) {
        return eligibityrepo.save(eligibity);
    }

    public Eligibity updateeligdatabyid(Long id, Eligibity eligibity1) {
        Eligibity e=eligibityrepo.findById(id).orElse(null);
        e.setE_name(eligibity1.getE_name());
        return eligibityrepo.save(e);
    }

    public String deleteeliddatabyid(Long id) {
        eligibityrepo.deleteById(id);
        return "data deleted successfully";
    }
}
