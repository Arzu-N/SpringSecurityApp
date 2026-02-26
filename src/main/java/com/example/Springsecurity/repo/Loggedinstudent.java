package com.example.Springsecurity.repo;

import com.example.Springsecurity.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;

public class Loggedinstudent extends User {
    private final Student student;
    public Loggedinstudent(Student student,String username, String password, Collection<? extends GrantedAuthority> authorities) {
        super(username, password, authorities);
        this.student=student;}
    public Student getStudent() {
        return student;
    }
}
