package com.student.collect.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 信息提交请求DTO
 */
@Data
public class SubmissionRequest {
    
    @NotNull(message = "模板ID不能为空")
    private Long templateId;
    
    @NotNull(message = "学生ID不能为空")
    private Long studentId;
    
    /**
     * 提交的数据(JSON格式)
     */
    private String submittedData;
}
