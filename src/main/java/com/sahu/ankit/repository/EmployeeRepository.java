package com.sahu.ankit.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.sahu.ankit.entity.Emp;

@Repository
public interface EmployeeRepository extends JpaRepository<Emp, Long> ,JpaSpecificationExecutor<Emp>{

	Optional<Emp> findByName(String name);

	Optional<Emp> findById(Long Id);

}
