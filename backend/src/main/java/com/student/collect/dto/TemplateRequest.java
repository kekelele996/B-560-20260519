package com.student.collect.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 信息模板请求DTO
 */
@Data
public class TemplateRequest {
    
    @NotBlank(message = "模板名称不能为空")
    @Size(max = 100, message = "模板名称长度不能超过100个字符")
    private String name;
    
    @Size(max = 500, message = "模板描述长度不能超过500个字符")
    private String description;
    
    /**
     * 字段配置(JSON格式)
     */
    private String fieldsConfig;
    
    /**
     * 状态: 0-停用, 1-启用
     */
    private Integer status = 1;
    
    /**
     * 开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;
    
    /**
     * 结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;
}

