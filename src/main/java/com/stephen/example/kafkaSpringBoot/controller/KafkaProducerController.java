package com.stephen.example.kafkaSpringBoot.controller;

import com.stephen.example.kafkaSpringBoot.model.Employee;
import com.stephen.example.kafkaSpringBoot.service.EmployeeMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class KafkaProducerController {

    @Autowired
    EmployeeMessageService employeeMessageService;

    @PostMapping("/post")
    public ResponseEntity<?> publishMessages(@RequestBody Employee employee){

        return ResponseEntity.ok(employeeMessageService.produceMessage(employee));
    }

    @PostMapping("/bulkpost")
    public ResponseEntity<?> publishBulkMessages(@RequestParam String dept,@RequestParam int count){
        for(int i=1; i <count; i++) {
            Employee employee = new Employee();
            employee.setId(i);
            employee.setDept(dept);
            employee.setName("Emp"+i);
            employee.setSalary("150k");
            employee.setAddress("Chennai");
            employeeMessageService.produceMessage(employee);
        }
        return ResponseEntity.ok("posted");
    }
}
