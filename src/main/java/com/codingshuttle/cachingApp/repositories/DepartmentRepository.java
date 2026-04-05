package com.codingshuttle.cachingApp.repositories;

import com.codingshuttle.cachingApp.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}