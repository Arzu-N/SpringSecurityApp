package com.example.Springsecurity.repo;

import com.example.Springsecurity.entity.Student;

import java.util.List;

 public interface Istudentrepo {
     List<Student> getlist() ;
     void insert(Student obj);

     void update(Student obj);

     void deleteById(Integer id);

     Student findbiyid(int id);

     List<Student>getlist(String name,String surname,String email,Integer age,Integer universityid);
 List<Student>findentity();}