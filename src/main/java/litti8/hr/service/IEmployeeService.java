package litti8.hr.service;

import litti8.hr.model.Employee;

import java.util.List;

public interface IEmployeeService {

    public List<Employee> getAllEmployees();

    public Employee getEmployeeById(Integer employeeId);

    public Employee saveEmployee(Employee employee);

    public void deleteEmployee(Employee employee);
}
