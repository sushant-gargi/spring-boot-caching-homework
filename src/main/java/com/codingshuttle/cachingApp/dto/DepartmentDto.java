package com.codingshuttle.cachingApp.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class DepartmentDto implements Serializable {
    private Long id;
    private String dptTitle;
}