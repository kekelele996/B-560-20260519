package com.student.collect.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 学生信息实体类
 */
@Data
@TableName("student")
public class Student {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 学号
     */
    private String studentNo;
    
    /**
     * 姓名
     */
    private String name;
    
    /**
     * 性别: 男/女
     */
    private String gender;
    
    /**
     * 出生日期
     */
    private LocalDate birthDate;
    
    /**
     * 身份证号
     */
    private String idCard;
    
    /**
     * 手机号
     */
    private String phone;
    
    /**
     * 邮箱
     */
    private String email;
    
    /**
     * 民族
     */
    private String ethnicity;
    
    /**
     * 政治面貌
     */
    private String politicalStatus;
    
    /**
     * 家庭住址
     */
    private String address;
    
    /**
     * 紧急联系人
     */
    private String emergencyContact;
    
    /**
     * 紧急联系电话
     */
    private String emergencyPhone;
    
    /**
     * 健康状况
     */
    private String healthStatus;
    
    /**
     * 入学年份
     */
    private Integer enrollmentYear;
    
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
     * 备注
     */
    private String remarks;
    
    /**
     * 状态: 0-未提交, 1-待审核, 2-已通过, 3-已退回
     */
    private Integer status;
    
    /**
     * 创建人ID
     */
    private Long createdBy;
    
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
