package com.sahu.ankit.specification;

import org.springframework.data.jpa.domain.Specification;

import com.sahu.ankit.entity.Emp;

public class EmployeeSpecification {

    public static Specification<Emp> hasName(String name) {

        return (root, query, cb) ->
                cb.equal(root.get("name"), name);
    }
}