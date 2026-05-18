package com.student.collect.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;

/**
 * 学生信息请求DTO
 */
@Data
public class StudentRequest {
    
    @NotBlank(message = "学号不能为空")
    @Size(max = 20, message = "学号长度不能超过20个字符")
    private String studentNo;
    
    @NotBlank(message = "姓名不能为空")
    @Size(max = 50, message = "姓名长度不能超过50个字符")
    private String name;
    
    @NotBlank(message = "性别不能为空")
    @Pattern(regexp = "^(男|女)$", message = "性别只能是男或女")
    private String gender;
    
    @NotNull(message = "出生日期不能为空")
    @Past(message = "出生日期必须是过去的日期")
    private LocalDate birthDate;
    
    @NotBlank(message = "身份证号不能为空")
    @Pattern(regexp = "^[1-9]\\d{5}(18|19|20)\\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\\d{3}[0-9Xx]$", 
             message = "身份证号格式不正确")
    private String idCard;
    
    @NotBlank(message = "手机号不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String phone;
    
    @Email(message = "邮箱格式不正确")
    private String email;
    
    @Size(max = 20, message = "民族长度不能超过20个字符")
    private String ethnicity;
    
    @Size(max = 50, message = "政治面貌长度不能超过50个字符")
    private String politicalStatus;
    
    @Size(max = 200, message = "家庭住址长度不能超过200个字符")
    private String address;
    
    @Size(max = 50, message = "紧急联系人长度不能超过50个字符")
    private String emergencyContact;
    
    @Pattern(regexp = "^(|1[3-9]\\d{9})$", message = "紧急联系电话格式不正确")
    private String emergencyPhone;
    
    @Size(max = 100, message = "健康状况长度不能超过100个字符")
    private String healthStatus;
    
    private Integer enrollmentYear;
    
    @Size(max = 50, message = "班级名称长度不能超过50个字符")
    private String className;
    
    @Size(max = 100, message = "专业名称长度不能超过100个字符")
    private String major;
    
    @Size(max = 100, message = "学院名称长度不能超过100个字符")
    private String college;
    
    @Size(max = 500, message = "备注长度不能超过500个字符")
    private String remarks;
}
