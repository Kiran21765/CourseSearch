package com.example.CHINKIVASH.Service;

import com.example.CHINKIVASH.Entity.Users;
import com.example.CHINKIVASH.Repository.Rolesrepo;
import com.example.CHINKIVASH.Repository.Userrepo;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Userservice {
    @Autowired
    private  Userrepo userrepo;
    @Autowired
    Rolesrepo rolesrepo;
    public  List<Users> getuserdata() {
        return userrepo.findAll();
    }

    public Users getuserdatabyid(Long id) {
        return userrepo.findById(id).orElse(null);
    }

    public Users insertuserdata(Users users) {
        return userrepo.save(users);
    }

    public Users updateuserdatabyid(Long id,Users users) {
        Users u=userrepo.findById(id).orElse(null);
        u.setUser_name(users.getUser_name());
        u.setUser_email(users.getUser_email());
        u.setUser_password(users.getUser_password());
        u.setUser_phone_num(users.getUser_phone_num());
        u.setRole_id(users.getRole_id());
        return userrepo.save(u);

    }

    public String deletedatabyid(Long id) {
        userrepo.deleteById(id);
        return "data deleted successfully";
    }
}
