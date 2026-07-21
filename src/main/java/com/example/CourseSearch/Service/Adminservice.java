package com.example.CourseSearch.Service;

import com.example.CourseSearch.Entity.Admin;
import com.example.CourseSearch.Repository.Adminrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class Adminservice {
    @Autowired
    Adminrepo adminrepo;
    public List<Admin> getadmindata() {
        return adminrepo.findAll();
    }
    public Admin getadmindatabyid(Long id) {
        return adminrepo.findById(id).orElse(null);
    }

    public Admin inseradmintdata(Admin admin) {
        return adminrepo.save(admin);
    }

    public Admin updateuserdatabyid(Long id, Admin admin1) {
        Admin a=adminrepo.findById(id).orElse(null);
        a.setA_name(admin1.getA_name());
        a.setA_email(admin1.getA_email());
        a.setA_password(admin1.getA_password());
        return adminrepo.save(a);
    }

    public String deleteadmindatabyid(Long id) {
        adminrepo.deleteById(id);
        return "data deleted successfully";
    }
}
