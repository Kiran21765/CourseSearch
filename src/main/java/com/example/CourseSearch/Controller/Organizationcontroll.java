package com.example.CourseSearch.Controller;

import com.example.CourseSearch.Entity.Organization;
import com.example.CourseSearch.Service.Organizationservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/organization")
public class Organizationcontroll {

    @Autowired
    private Organizationservice organizationservice;
    @GetMapping("/ofetch")
    public List<Organization> getorganizationdata() {
        return organizationservice.getorgdata();
    }
    @GetMapping("/ofetch/{id}")
    public Organization getorganizationdatabyid(@PathVariable Long id) {
        return organizationservice.getorgdatabyid(id);
    }
    @PostMapping("/oinsert")
    public Organization insertorganizationdata(@RequestBody Organization organization) {
        return organizationservice.insertorgdata(organization);
    }
    @PutMapping("/oupdate/{id}")
    public Organization updateorganizationdatabyid(@PathVariable Long id,
            @RequestBody Organization organization) {
        return organizationservice.updateorgdatabyid(id, organization);
    }
    @DeleteMapping("/odelete/{id}")
    public String deleteorganizationdatabyid(@PathVariable Long id) {
        return organizationservice.deleteorgdatabyid(id);
    }
}