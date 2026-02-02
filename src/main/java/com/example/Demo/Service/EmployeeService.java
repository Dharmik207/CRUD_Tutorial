package com.example.Demo.Service;

import com.example.Demo.Model.Employee;
import com.example.Demo.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

//    For Save employee
    public Employee saveEmployee(Employee emp) {

        return repository.save(emp);
    }

//    For Get All employee
    public List<Employee> getAllEmployees() {

        return repository.findAll();
    }

//    For Get employee byID
    public Employee getEmployeeById(int id) {
        Optional<Employee> data = repository.findById(id);
        return data.orElse( new Employee("Null", "Null", 0 ));
    }

//    For Update employee
    public Employee updateEmployee(int id, Employee newData) {
        Optional<Employee> oldData = repository.findById(id);

        if(oldData.isPresent()) {
            Employee employee = oldData.get();
            employee.setId(newData.getId());
            employee.setFirstName(newData.getFirstName());
            employee.setLastName(newData.getLastName());
            employee.setAge(newData.getAge());
            return repository.save(employee);
        }
        return null;
    }

//    For Delete employee
    public String deleteEmployee(int id) {
        if(repository.existsById(id)) {
            repository.deleteById(id);
            return "Employee deleted successfully!";
        }
        return "Employee not found.";
    }
}


//    to add data without using MySQL
//   List<Employee> employees = Arrays.asList(
//        new Employee(1, "Alex", 28),
//        new Employee(2, "Mary", 34),
//        new Employee(3, "Robert", 45),
//        new Employee(4, "Patric", 22),
//        new Employee(5, "John", 31),
//        new Employee(6, "David", 33),
//        new Employee(7, "Donald", 25),
//        new Employee(8, "Joseph", 30),
//        new Employee(9, "Jessica", 27),
//        new Employee(10, "Karan", 44));