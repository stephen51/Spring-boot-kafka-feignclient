package com.stephen.example.kafkaSpringBoot.model;

import lombok.Data;

@Data
public class Employee {
    private int id;
    private String name;
    private String dept;
    private String salary;
    private String address;
}
