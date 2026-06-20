package com.example.CHINKIVASH.Service;
import com.example.CHINKIVASH.Entity.Organization;
import com.example.CHINKIVASH.Repository.Organizatonrepo;
import com.example.CHINKIVASH.Repository.Organizatonrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Organizationservice {

    @Autowired
    Organizatonrepo organizatonrepo;

    public List<Organization> getorgdata() {
        return organizatonrepo.findAll();
    }

    public Organization getorgdatabyid(Long id) {
        return organizatonrepo.findById(id).orElse(null);
    }

    public Organization insertorgdata(Organization organization) {
        return organizatonrepo.save(organization);
    }

    public Organization updateorgdatabyid(Long id, Organization organization1) {

        Organization org = organizatonrepo.findById(id).orElse(null);
        org.setO_name(organization1.getO_name());
        org.setO_city(organization1.getO_city());
        org.setO_address(organization1.getO_address());
        org.setO_contact(organization1.getO_contact());
        org.setO_website(organization1.getO_website());
        return organizatonrepo.save(org);
    }
    public String deleteorgdatabyid(Long id) {
        organizatonrepo.deleteById(id);
        return "Organization deleted successfully";

    }
}
