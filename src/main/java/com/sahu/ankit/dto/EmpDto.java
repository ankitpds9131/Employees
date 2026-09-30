package com.sahu.ankit.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter


public class EmpDto {
	
	private Long id;

    private String name;

    private String email;

    private String department;

    private Double salary;

}
