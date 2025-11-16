package com.example.Latest.Model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true)
    private String name;

    private LocalDate dob;

    public Integer getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public LocalDate getDob(){
        return dob;
    }

    public void setId(Integer id){
        this.id = id;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setDob(LocalDate date){
        this.dob = date;
    }
}
