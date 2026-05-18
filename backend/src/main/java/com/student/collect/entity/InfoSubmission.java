package com.student.collect.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 信息提交记录实体类
 */
@Data
@TableName("info_submission")
public class InfoSubmission {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 模板ID
     */
    private Long templateId;
    
    /**
     * 学生ID
     */
    private Long studentId;
    
    /**
     * 提交的数据(JSON格式)
     */
    private String submittedData;
    
    /**
     * 状态: 0-待审核, 1-已通过, 2-已退回
     */
    private Integer status;
    
    /**
     * 提交时间
     */
    private LocalDateTime submittedAt;
    
    /**
     * 审核人ID
     */
    private Long reviewedBy;
    
    /**
     * 审核时间
     */
    private LocalDateTime reviewedAt;
    
    /**
     * 审核意见
     */
    private String reviewComment;
    
    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
    
    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
    
    /**
     * 逻辑删除标记
     */
    @TableLogic
    private Integer deleted;
}
