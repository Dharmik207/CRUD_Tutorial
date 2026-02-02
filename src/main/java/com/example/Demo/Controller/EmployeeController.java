package com.example.Demo.Controller;

import com.example.Demo.Model.Employee;
import com.example.Demo.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @PostMapping("/add")
    public Employee addEmployee(@RequestBody Employee employee) {

        return service.saveEmployee(employee);
    }

    @GetMapping("/all")
    public List<Employee> getAll() {

        return service.getAllEmployees();
    }

    @GetMapping("/all/{id}")
    public Employee getById(@PathVariable int id) {

        return service.getEmployeeById(id);
    }

    @PutMapping("/update/{id}")
    public Employee update(@PathVariable int id, @RequestBody Employee employee) {
        return service.updateEmployee(id, employee);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {

        return service.deleteEmployee(id);
    }
}
