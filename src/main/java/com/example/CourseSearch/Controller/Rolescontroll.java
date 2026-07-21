package com.example.CourseSearch.Controller;
import com.example.CourseSearch.Entity.Roles;
import com.example.CourseSearch.Service.Rolesservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/role")
public class Rolescontroll {

    @Autowired
    private Rolesservice rolesservice;

    @GetMapping("/rfetch")
    public List<Roles> getroledata() {
        return rolesservice.getroledata();
    }

    @GetMapping("/rfetch/{id}")
    public Roles getroledatabyid(@PathVariable Long id) {
        return rolesservice.getroledatabyid(id);
    }

    @PostMapping("/rinsert")
    public Roles insertroledata(@RequestBody Roles roles) {
        return rolesservice.insertroledata(roles);
    }

    @PutMapping("/rupdate/{id}")
    public Roles updateroledatabyid(@PathVariable Long id, @RequestBody Roles roles) {
        return rolesservice.updateroledatabyid(id, roles);
    }

    @DeleteMapping("/rdelete/{id}")
    public String deleteroledatabyid(@PathVariable Long id) {
        return rolesservice.deleteroledatabyid(id);
    }
}