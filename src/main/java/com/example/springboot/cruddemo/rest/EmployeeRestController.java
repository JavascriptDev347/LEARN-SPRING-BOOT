package com.example.springboot.cruddemo.rest;

import com.example.springboot.cruddemo.entity.Employee;
import com.example.springboot.cruddemo.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {
    private EmployeeService employeeService;

    //    quick and dirty : inject employee dao
    public EmployeeRestController(EmployeeService theEmployeeService) {
        this.employeeService = theEmployeeService;
    }

    //    expose "/employees" and return all of employees
    @GetMapping("/employees")
    public List<Employee> getList() {
        return employeeService.findAll();
    }

    @GetMapping("/employees/{id}")
    public Employee getById(@PathVariable("id") int id) {
        Employee theEmployee = employeeService.findById(id);
        if (theEmployee == null) {
            throw new RuntimeException("Employee not found id: " + id);
        }
        return theEmployee;
    }

    //    add mapping for POST employees -  add new employee
    @PostMapping("/employees")
    public Employee save(@RequestBody Employee theEmployee) {
        // check insert or updata
        theEmployee.setId(0);
        Employee dbEmployee = employeeService.save(theEmployee);
        return dbEmployee;
    }

    @PutMapping("/employees")
    public Employee update(@RequestBody Employee theEmployee) {
        Employee dbEmployee = employeeService.save(theEmployee);

        return dbEmployee;
    }

    @DeleteMapping("/employees/{id}")
    public String delete(@PathVariable("id") int id) {
        Employee theEmployee = employeeService.findById(id);
        if (theEmployee == null) {
            throw new RuntimeException("Emplyee not found id : " + id);
        }
        employeeService.deleteById(id);

        return "Employee deleted " + id;
    }
}
