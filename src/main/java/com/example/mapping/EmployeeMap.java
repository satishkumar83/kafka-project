package com.example.mapping;

import com.example.model.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface EmployeeMap {

    EmployeeMap INSTANCE = Mappers.getMapper(EmployeeMap.class);
    Employee toModel(com.example.dto.Employee employeeDto);
    com.example.dto.Employee toDTO(Employee employeeEntity);

}
