package com.ems.ems.Service;

import com.ems.ems.Controller.EmployeeController;
import com.ems.ems.Model.Employee;
import com.ems.ems.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {


    @Autowired
    private EmployeeRepository repo;

    public  Employee createEmployee(Employee e){

        return repo.save(e);

    }

}
