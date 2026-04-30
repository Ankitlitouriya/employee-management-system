package com.ems.ems.Service;

import com.ems.ems.Model.Employee;
import com.ems.ems.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {


    @Autowired
    private EmployeeRepository repo;

    public  Employee createEmployee(Employee e){

        return repo.save(e);

    }

    public Employee getEmployeeById(int id ){
        return repo.findById(id).orElse(null);
    }
    public List<Employee> getAllEmployee(){
        return repo.findAll();
    }

}
