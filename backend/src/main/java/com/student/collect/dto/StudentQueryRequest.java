package com.student.collect.dto;

import lombok.Data;

/**
 * 学生查询请求DTO
 */
@Data
public class StudentQueryRequest {
    
    /**
     * 当前页码
     */
    private Integer page = 1;
    
    /**
     * 每页大小
     */
    private Integer size = 10;
    
    /**
     * 学号
     */
    private String studentNo;
    
    /**
     * 姓名
     */
    private String name;
    
    /**
     * 班级
     */
    private String className;
    
    /**
     * 专业
     */
    private String major;
    
    /**
     * 学院
     */
    private String college;
    
    /**
     * 状态
     */
    private Integer status;
    
    /**
     * 入学年份
     */
    private Integer enrollmentYear;
}
