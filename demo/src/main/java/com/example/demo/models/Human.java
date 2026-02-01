package com.example.demo.models;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Human {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private  int height;
    private int weight;

    public Human(){}


    public Human(int height, int weight){
        this.height=height;
        this.weight=weight;
    }
}
