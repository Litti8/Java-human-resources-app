package litti8.hr.controller;

import litti8.hr.exception.ResourceNotFoundException;
import litti8.hr.model.Employee;
import litti8.hr.service.IEmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("hr-app")
@CrossOrigin(value = "http://localhost:3000")
public class EmployeeController {

    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeController.class);

    private final IEmployeeService employeeService;

    public EmployeeController(IEmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Retrieve all employees: http://localhost:8080/hr-app/employees
    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {

        var employees = employeeService.getAllEmployees();

        logger.info("Fetching all employees, number of employees: {}",
                employees.size());

        return employees;
    }

    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody Employee employee) {
        var newEmployee = employeeService.saveEmployee(employee);

        logger.info("Added new employee with id: {}",
                newEmployee.getEmployeeId());

        return newEmployee;
    }

    @GetMapping("/employees/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable("id") Integer employeeId) {

        Employee employee = employeeService.getEmployeeById(employeeId);
        if(employee == null) {
            throw new ResourceNotFoundException("Employee not found with id: " + employeeId);
        }
        logger.info("Fetching employee with id: {}", employeeId);
        return ResponseEntity.ok(employee);
    }

    @PutMapping("/employees/{id}")
    public ResponseEntity<Employee>
        updateEmployee(@PathVariable("id") Integer employeeId,
                       @RequestBody Employee employeeDetails) {

        Employee employee = employeeService.getEmployeeById(employeeId);
        if(employee == null) {
            throw new ResourceNotFoundException("Employee not found with id: " + employeeId);
        }

        employee.setName(employeeDetails.getName());
        employee.setDepartment(employeeDetails.getDepartment());
        employee.setSalary(employeeDetails.getSalary());

        employeeService.saveEmployee(employee);
        logger.info("Updated employee with id: {}", employeeId);
        return ResponseEntity.ok(employee);
    }

}
