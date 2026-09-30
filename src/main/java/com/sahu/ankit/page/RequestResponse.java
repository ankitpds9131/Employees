package com.sahu.ankit.page;

import java.util.List;

import com.sahu.ankit.dto.EmpDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder


public class RequestResponse {
	private int pageNumber;
	private int pageSize;
	private int numberOfRecord;
	private Long totelElement;
	
	private List<EmpDto> dtos;

}
