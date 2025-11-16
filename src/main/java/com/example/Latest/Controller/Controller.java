package com.example.Latest.Controller;


import com.example.Latest.Model.Student;
import com.example.Latest.Service.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "http://localhost:2001")
public class Controller {

    @Autowired
    Service service;

    @GetMapping("receive")
    public List<Student> getAll(){
        return service.getALl();
    }

    @PostMapping("save")
    public Student save(@RequestBody Student student){
        return service.store(student);
    }

    @GetMapping("receive/{id}")
    public Optional<Student> getAll(@PathVariable Integer id){
        return service.getById(id);
    }

    @PutMapping("update/{id}")
    public Student update(@PathVariable Integer id, @RequestBody Student student){
       return service.modify(id, student);
    }

    @DeleteMapping("delete/{id}")
    public String delete(@PathVariable Integer id){
        return service.delete(id);
    }

}
