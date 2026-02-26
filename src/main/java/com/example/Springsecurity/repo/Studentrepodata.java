package com.example.Springsecurity.repo;

import com.example.Springsecurity.entity.Student;
import com.example.Springsecurity.entity.Studentprojection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/*public interface Mydatastudentrepo extends JpaRepository<Student,Integer> { //queryni adla yaziriq,avtomatik sql e cevrilir
    List<Student> findbyNameandSurname(String name,String surname);
}*/
@Repository
public interface Studentrepodata extends JpaRepository<Student,Integer> { //data jpa library
  Optional<Student> findByEmail(String email);
}