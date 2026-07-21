package com.example.CourseSearch.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsService1 implements UserDetailsService {
    @Autowired
    private Users1repo users1repo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users1 obj=users1repo.findByname(username);
        return new UserPrincipal(obj);
    }
}
