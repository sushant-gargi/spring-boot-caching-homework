package com.codingshuttle.cachingApp.services.impl;

import com.codingshuttle.cachingApp.dto.DepartmentDto;
import com.codingshuttle.cachingApp.entities.Department;
import com.codingshuttle.cachingApp.exceptions.ResourceNotFoundException;
import com.codingshuttle.cachingApp.repositories.DepartmentRepository;
import com.codingshuttle.cachingApp.services.DepartmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final ModelMapper modelMapper;
    private final String CACHE_NAME = "departments";

    @Override
    @Cacheable(cacheNames = CACHE_NAME, key = "#id")
    public DepartmentDto getDepartmentById(Long id) {
        log.info("Fetching department with id: {}", id);
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
        return modelMapper.map(department, DepartmentDto.class);
    }

    @Override
    @CachePut(cacheNames = CACHE_NAME, key = "#result.id")
    public DepartmentDto createDepartment(DepartmentDto departmentDto) {
        log.info("Creating department: {}", departmentDto.getDptTitle());
        Department department = modelMapper.map(departmentDto, Department.class);
        Department saved = departmentRepository.save(department);
        return modelMapper.map(saved, DepartmentDto.class);
    }

    @Override
    @CachePut(cacheNames = CACHE_NAME, key = "#id")
    public DepartmentDto updateDepartment(Long id, DepartmentDto departmentDto) {
        log.info("Updating department with id: {}", id);
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
        department.setDptTitle(departmentDto.getDptTitle());
        Department saved = departmentRepository.save(department);
        return modelMapper.map(saved, DepartmentDto.class);
    }

    @Override
    @CacheEvict(cacheNames = CACHE_NAME, key = "#id")
    public void deleteDepartment(Long id) {
        log.info("Deleting department with id: {}", id);
        if (!departmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Department not found with id: " + id);
        }
        departmentRepository.deleteById(id);
    }
}