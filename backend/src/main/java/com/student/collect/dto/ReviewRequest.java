package com.student.collect.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 审核请求DTO
 */
@Data
public class ReviewRequest {
    
    @NotNull(message = "审核状态不能为空")
    private Integer status;
    
    private String reviewComment;
}
