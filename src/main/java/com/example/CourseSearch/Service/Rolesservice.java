package com.example.CourseSearch.Service;
import com.example.CourseSearch.Entity.Roles;
import com.example.CourseSearch.Repository.Rolesrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class Rolesservice {
    @Autowired
     Rolesrepo rolesrepo;
    public List<Roles> getroledata() {
        return rolesrepo.findAll();
    }
    public Roles getroledatabyid(Long id) {
        return rolesrepo.findById(id).orElse(null);
    }
    public Roles insertroledata(Roles roles) {
        return rolesrepo.save(roles);
    }
    public Roles updateroledatabyid(Long id, Roles roles) {
        Roles r = rolesrepo.findById(id).orElse(null);
            r.setRole_name(roles.getRole_name());
            return rolesrepo.save(r);
    }
    public String deleteroledatabyid(Long id) {
        rolesrepo.deleteById(id);
        return "Roledata deleted successfully";
    }
}