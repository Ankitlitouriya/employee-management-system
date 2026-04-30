package com.ems.ems.Controller;

import com.ems.ems.Model.Employee;
import com.ems.ems.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/addEmployee")
    public Employee addEmployee(@RequestBody Employee e){
        return  employeeService.createEmployee(e);
    }

    @GetMapping("/{id}")

    public Employee createEmployeeById(@PathVariable int id){
        return employeeService.getEmployeeById(id);
    }

    @GetMapping("/getAllEmployee")

    public List<Employee> GetAllEmp(){
        return employeeService.getAllEmployee();
    }


}
