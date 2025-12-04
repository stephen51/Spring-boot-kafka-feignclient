package com.stephen.example.kafkaSpringBoot.config;


import com.stephen.example.kafkaSpringBoot.model.ObjectRaw;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name="object-service") //, configuration = FeignConfiguration.class
public interface ObjectFeignClient {

    @GetMapping("/objects")
    List<ObjectRaw> getAllObjects();

    @GetMapping("/objects/{id}")
    ObjectRaw getObjectById(@PathVariable String id);

    @GetMapping("/objects")
    List<ObjectRaw> getAllObjectsByIDs(@RequestParam List<String> id);

    @PostMapping("/objects")
    ObjectRaw addObject(@RequestBody ObjectRaw objectRaw);

    @PutMapping("/objects/{id}")
    ObjectRaw updateObjectById(@PathVariable String id, @RequestBody ObjectRaw objectRaw);

    @RequestMapping(path = "/objects/{id}",method = RequestMethod.PATCH)
    ObjectRaw patchObjectById(@PathVariable String id,
                              @RequestBody ObjectRaw objectRaw);

    @DeleteMapping("/objects/{id}")
    ObjectRaw deleteObjectById();




}
