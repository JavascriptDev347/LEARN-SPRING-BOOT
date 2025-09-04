package com.example.springboot.cruddemo.dao;

import com.example.springboot.cruddemo.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeDAOJpaImpl implements EmployeeDAO {
    //define fields for entityManaager
    private EntityManager entityManager;

    //    setup constructor injection
    public EmployeeDAOJpaImpl(EntityManager theEntityManager) {
        this.entityManager = theEntityManager;
    }

    @Override
    public List<Employee> findAll() {
//        create a query
        TypedQuery<Employee> theQuery = entityManager.createQuery("from Employee", Employee.class);
//        execute a query and get result
        List<Employee> employees = theQuery.getResultList();
//        return result
        return employees;
    }

    @Override
    public Employee findById(int theId) {
        // get employee
        Employee theEmployee = entityManager.find(Employee.class, theId);
        //return employee
        return theEmployee;
    }

    @Override
    public Employee save(Employee theEmployee) {
        //save employee
        Employee employee = entityManager.merge(theEmployee);
        //merge => if id ==0 insert/save else update
        return employee;
    }

    @Override
    public void deleteById(int theId) {
        //find employee by id
        Employee theEmployee = entityManager.find(Employee.class, theId);
        // delete
        entityManager.remove(theEmployee);
    }
}
