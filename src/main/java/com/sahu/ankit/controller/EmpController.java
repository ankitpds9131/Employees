
package com.sahu.ankit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sahu.ankit.dto.EmpDto;
import com.sahu.ankit.entity.Emp;
import com.sahu.ankit.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmpController {

    @Autowired
    private EmployeeService service;

    // 1. Save one employee
    @PostMapping("/save")
    public String saveEmployeeDetails(@RequestBody EmpDto dto) {
        return service.saveEmployeeDetails(dto);
    }

    // 2. Get employee by ID using PathVariable
    @GetMapping("/{id}")
    public EmpDto getEmployeeById(@PathVariable Long id) {
        return service.getEmployeeById(id);
    }

    // 3. Get employee by name using RequestParam
    @GetMapping("/getByName")
    public EmpDto getEmployeeByName(@RequestParam String name) {
        return service.getEmployeeByName(name);
    }

    // 4. Save multiple employees
    @PostMapping("/saveAll")
    public List<EmpDto> saveAllEmployee(@RequestBody List<EmpDto> dtos) {
        return service.saveAllEmployee(dtos);
    }

    // 5. Get all employees
    @GetMapping("/getAll")
    public List<EmpDto> getAllEmployees() {
        return service.getAllEmployees();
    }

    // 6. Search employee using Specification
    @GetMapping("/specification")
    public List<Emp> searchEmpDetails(
            @RequestParam(required = false) String name) {

        return service.seacrhEmpDetails(name);
    }
}
