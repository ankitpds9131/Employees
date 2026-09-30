package com.sahu.ankit;

import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

import com.sahu.ankit.dto.EmpDto;
import com.sahu.ankit.entity.Emp;

@Component
public class EmpMapper {

	public Emp convertToEntity(EmpDto dto) {

		return Emp.builder().name(dto.getName()).email(dto.getEmail()).department(dto.getDepartment())
				.salary(dto.getSalary()).build();

	}

	public EmpDto convertToDto(Emp emp) {
		return EmpDto.builder().id(emp.getId()).name(emp.getName()).email(emp.getName()).department(emp.getDepartment())
				.salary(emp.getSalary()).build();
	}

	public List<Emp> convertToEntity(List<EmpDto> dtos) {
		return dtos.stream().map(this::convertToEntity).collect(Collectors.toList());
	}

	public List<EmpDto> convertToDto(List<Emp> emps) {
		return emps.stream().map(this::convertToDto).collect(Collectors.toList());
	}
	

}
