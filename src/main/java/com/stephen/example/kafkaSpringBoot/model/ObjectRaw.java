package com.stephen.example.kafkaSpringBoot.model;

import lombok.Data;

import java.util.Map;

@Data
public class ObjectRaw {
    private Map<String,String> data;
    private String name;
    private String id;
    private String createdAt;
}
