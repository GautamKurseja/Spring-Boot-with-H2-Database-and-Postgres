package com.example.JdbcwithH2Datbase.serv;


import com.example.JdbcwithH2Datbase.Re.StudentRepo;
import com.example.JdbcwithH2Datbase.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    public StudentRepo getRepo() {
        return repo;
    }
@Autowired
    public void setRepo(StudentRepo repo) {
        this.repo = repo;
    }

    private StudentRepo repo;

    public void addStudent(Student s) {
        repo.save(s);
    }

    public List<Student> getStudents(){
      return   repo.findall();
    }
}
