package com.ems.ems.Controller;

import com.ems.ems.Model.Employee;
import com.ems.ems.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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

    public ResponseEntity<?> createEmployeeById(@PathVariable int id){

        Employee existing = employeeService.getEmployeeById(id);

        if (existing==null){return ResponseEntity.status(404).body("Employee Not found");}

        return ResponseEntity.ok().body(id);

//        return employeeService.getEmployeeById(id);
    }

    @GetMapping("/getAllEmployee")

    public List<Employee> GetAllEmp(){
        return employeeService.getAllEmployee();
    }

    @PutMapping("/{id}")

    public ResponseEntity<?> UpdateEmployee(@PathVariable int id, @RequestBody Employee e ){
            Employee update = employeeService.employeeUpdate(id,e);

            if (update == null){
                return  ResponseEntity.status(404).body("Employee Not found");}

            return ResponseEntity.ok(update);

    }

    @DeleteMapping("/{id}")

    public ResponseEntity<?>deletEmployee(@PathVariable int id){

        boolean isdeleted = employeeService.employeeDeleted(id);

        if (!isdeleted) {
            return ResponseEntity.status(404).body("employee not found ");
        }

        return ResponseEntity.ok("Employee Deleted Successfully");

    }


}
