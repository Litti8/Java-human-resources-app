package litti8.hr.controller;

import litti8.hr.model.Employee;
import litti8.hr.service.IEmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("rh-app")
@CrossOrigin(value = "http://localhost:3000")
public class EmployeeController {

    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeController.class);

    private final IEmployeeService employeeService;

    public EmployeeController(IEmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Retrieve all employees: http://localhost:8080/rh-app/employees
    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {

        var employees = employeeService.getAllEmployees();

        logger.info("Fetching all employees, number of employees: {}",
                employees.size());

        return employees;
    }

}
