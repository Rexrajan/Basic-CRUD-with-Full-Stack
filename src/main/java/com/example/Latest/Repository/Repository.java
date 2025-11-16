package com.example.Latest.Repository;


import com.example.Latest.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

@org.springframework.stereotype.Repository
public interface Repository extends JpaRepository<Student, Integer> {
}
