package com.example.Latest.Service;


import com.example.Latest.Model.Student;
import com.example.Latest.Repository.Repository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

@org.springframework.stereotype.Service
public class Service {

    @Autowired
    Repository repository;

    public List<Student> getALl(){
        return repository.findAll();
    }

    public Student store(Student student) {
        return repository.save(student);
    }

    public Optional<Student> getById(Integer id) {
        return repository.findById(id);
    }

    public String delete(Integer id) {
        Optional<Student> value = repository.findById(id);

        if (value.isPresent()){
            repository.deleteById(id);
            return "Record Deleted Successfully";
        }
        else
            return "Record doesn't exist";
    }

    public Student modify(Integer id, Student student) {
        Optional<Student> optional = repository.findById(id);

        if (optional.isPresent()) {
            Student value = optional.get();

            if (student.getName() != null) {
                value.setName(student.getName());
            }

            if (student.getDob() != null) {
                value.setDob(student.getDob());
            }

            return repository.save(value);
        } else {
            throw new RuntimeException("Record not found with this existing ID");
        }
    }
}
