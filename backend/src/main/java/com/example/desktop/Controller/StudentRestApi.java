package com.example.desktop.Controller;

import com.example.desktop.entity.Student;
import com.example.desktop.entity.StudentDAO;
import com.example.desktop.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
public class StudentRestApi {
    @Autowired
    StudentService dao;

    @GetMapping("api/students")
    public List<Student> findAll(){
        return dao.findAll();
    }
    @GetMapping("api/students/{key}")
    public Student findByKey(@PathVariable("key") String id){
        return dao.findById(id);
    }
    @PostMapping("api/students")
    public Student create(@RequestBody Student student){
        return dao.create(student);
    }
    @PutMapping("api/students/{key}")
    public Student update(@PathVariable("key") String key, @RequestBody Student student){
        return dao.update(student);
    }
    @DeleteMapping("api/students/{key}")
    public void delete(@PathVariable("key") String key){
        dao.deleteById(key);
    }
}
