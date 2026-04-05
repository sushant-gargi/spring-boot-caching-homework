package com.codingshuttle.cachingApp.services;

import com.codingshuttle.cachingApp.dto.DepartmentDto;

public interface DepartmentService {
    DepartmentDto getDepartmentById(Long id);
    DepartmentDto createDepartment(DepartmentDto departmentDto);
    DepartmentDto updateDepartment(Long id, DepartmentDto departmentDto);
    void deleteDepartment(Long id);
}