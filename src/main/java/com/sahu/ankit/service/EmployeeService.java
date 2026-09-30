package com.sahu.ankit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.sahu.ankit.EmpMapper;
import com.sahu.ankit.dto.EmpDto;
import com.sahu.ankit.entity.Emp;
import com.sahu.ankit.page.RequestResponse;
import com.sahu.ankit.repository.EmployeeRepository;
import com.sahu.ankit.specification.EmployeeSpecification;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    @Autowired
    private EmpMapper mapper;

    // Save single employee
    public String saveEmployeeDetails(EmpDto dto) {

        Emp convertToEntity = mapper.convertToEntity(dto);

        repository.save(convertToEntity);

        return "employee data save successfully";
    }

    // Save multiple employees
    public List<EmpDto> saveAllEmployee(List<EmpDto> dtos) {

        List<Emp> listOfEntities = mapper.convertToEntity(dtos);

        List<Emp> savedEmployees = repository.saveAll(listOfEntities);

        return mapper.convertToDto(savedEmployees);
    }

    // Get all employees
    public List<EmpDto> getAllEmployees() {

        List<Emp> employees = repository.findAll();

        return mapper.convertToDto(employees);
    }

    // Find employee by ID
    public EmpDto getEmployeeById(Long id) {

        Emp emp = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        return mapper.convertToDto(emp);
    }

    // Find employee by name
    public EmpDto getEmployeeByName(String name) {

        Emp emp = repository.findByName(name)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        return mapper.convertToDto(emp);
    }

    // Search employee by name using Specification
    public List<Emp> seacrhEmpDetails(String name) {

        Specification<Emp> spec =
                Specification.where(EmployeeSpecification.hasName(name));

        return repository.findAll(spec);
    }

    // Pagination + Sorting
    public RequestResponse fetchdetails(
            int pageNumber,
            int pageSize,
            int numberOfRecord,
            int totalElement,
            String sortBy,
            String sortDirection) {

        Direction direction;

        if (sortDirection.equalsIgnoreCase("asc")) {
            direction = Direction.ASC;
        } else {
            direction = Direction.DESC;
        }

        Sort sort = Sort.by(direction, sortBy);

        PageRequest pageRequest =
                PageRequest.of(pageNumber, pageSize, sort);

        Page<Emp> page = repository.findAll(pageRequest);

        List<EmpDto> employees =
                mapper.convertToDto(page.getContent());

        return RequestResponse.builder()
                .dtos(employees)
                .pageNumber(pageNumber)
                .pageSize(pageSize)
                .numberOfRecord(page.getNumberOfElements())
                .totelElement(page.getTotalElements())
                .build();
    }
}