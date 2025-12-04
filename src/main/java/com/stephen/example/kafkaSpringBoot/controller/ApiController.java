package com.stephen.example.kafkaSpringBoot.controller;


import com.stephen.example.kafkaSpringBoot.config.ObjectFeignClient;
import com.stephen.example.kafkaSpringBoot.model.ObjectRaw;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiController {

    @Autowired
    ObjectFeignClient objectFeignClient;


    @GetMapping("/objects")
    public ResponseEntity<?> getAllObjects(){
        return ResponseEntity.ok(objectFeignClient.getAllObjects());
    }

    @GetMapping("/objects/{id}")
    public ResponseEntity<?> getObjectById(@PathVariable String id){
        return ResponseEntity.ok(objectFeignClient.getObjectById(id));
    }
    /*@GetMapping("/objects")
    public ResponseEntity<?> getObjectsByIds(@RequestParam List<String> ids){
        return ResponseEntity.ok(objectFeignClient.getAllObjectsByIDs(ids));
    }*/

    @GetMapping("/objectsByIDs")
    public ResponseEntity<?> getAllObjectsByIDs(@RequestParam List<String> id){
        return ResponseEntity.ok(objectFeignClient.getAllObjectsByIDs(id));
    }

    @PostMapping("/objects")
    public ResponseEntity<?> addObject(@RequestBody ObjectRaw objectRaw){
        return ResponseEntity.ok(objectFeignClient.addObject(objectRaw));
    }

    @PutMapping("/objects/{id}")
    public ResponseEntity<?> updateObjectById(@PathVariable String id, @RequestBody ObjectRaw objectRaw){
        return ResponseEntity.ok(objectFeignClient.updateObjectById(id,objectRaw));
    }

    @PatchMapping("/objects/{id}")
    public ResponseEntity<?> patchObjectById(@PathVariable String id, @RequestBody ObjectRaw objectRaw){
        return ResponseEntity.ok(objectFeignClient.patchObjectById(id,objectRaw));
    }

    @DeleteMapping("/objects/{id}")
    public ResponseEntity<?> deleteObjectById(){
        return ResponseEntity.ok(objectFeignClient.deleteObjectById());
    }

}
