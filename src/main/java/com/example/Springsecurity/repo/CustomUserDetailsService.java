package com.example.Springsecurity.repo;

import com.example.Springsecurity.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Optional;

@Component
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private Studentrepodata repo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Student student = repo.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    return new Loggedinstudent(student,student.getEmail(),student.getPassword(), Arrays.asList(new SimpleGrantedAuthority("ROLE_ADMIN")));
}}
