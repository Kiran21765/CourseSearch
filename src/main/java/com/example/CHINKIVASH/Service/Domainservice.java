package com.example.CHINKIVASH.Service;

import com.example.CHINKIVASH.Entity.Domain;
import com.example.CHINKIVASH.Entity.Eligibity;
import com.example.CHINKIVASH.Repository.Domainrepo;
import com.example.CHINKIVASH.Repository.Eligibityrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class Domainservice {
    @Autowired
    Domainrepo domainrepo;
    @Autowired
    Eligibityrepo eligibityrepo;
    public List<Domain> getdomaindata() {
        return domainrepo.findAll();
    }

    public Domain getdomaindatabyid(Long id) {
        return domainrepo.findById(id).orElse(null);
    }

    public Domain insertdomindata(Domain domain) {
        return domainrepo.save(domain);
    }

    public Domain updatedomaindatabyid(Long id, Domain domain1) {
        Domain d=domainrepo.findById(id).orElse(null);
        d.setD_name(domain1.getD_name());
        d.setEligibity(domain1.getEligibity());
        return domainrepo.save(d);
    }

    public String deletedatabyid(Long id) {
        domainrepo.deleteById(id);
        return "data deleted successfully";
    }
}
