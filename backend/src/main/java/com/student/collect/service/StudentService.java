package com.student.collect.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.student.collect.common.PageResult;
import com.student.collect.dto.StudentQueryRequest;
import com.student.collect.dto.StudentRequest;
import com.student.collect.entity.Student;
import com.student.collect.enums.StudentStatus;
import com.student.collect.exception.BusinessException;
import com.student.collect.mapper.StudentMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 学生信息服务
 */
@Service
public class StudentService {
    
    private static final Logger log = LoggerFactory.getLogger(StudentService.class);
    
    @Autowired
    private StudentMapper studentMapper;
    
    /**
     * 分页查询学生列表
     */
    public PageResult<Student> listStudents(StudentQueryRequest query) {
        log.debug("查询学生列表: page={}, size={}", query.getPage(), query.getSize());
        
        Page<Student> page = new Page<>(query.getPage(), query.getSize());
        LambdaQueryWrapper<Student> wrapper = new LambdaQueryWrapper<>();
        
        // 构建查询条件
        if (StringUtils.hasText(query.getStudentNo())) {
            wrapper.like(Student::getStudentNo, query.getStudentNo());
        }
        if (StringUtils.hasText(query.getName())) {
            wrapper.like(Student::getName, query.getName());
        }
        if (StringUtils.hasText(query.getClassName())) {
            wrapper.like(Student::getClassName, query.getClassName());
        }
        if (StringUtils.hasText(query.getMajor())) {
            wrapper.like(Student::getMajor, query.getMajor());
        }
        if (StringUtils.hasText(query.getCollege())) {
            wrapper.like(Student::getCollege, query.getCollege());
        }
        if (query.getStatus() != null) {
            wrapper.eq(Student::getStatus, query.getStatus());
        }
        if (query.getEnrollmentYear() != null) {
            wrapper.eq(Student::getEnrollmentYear, query.getEnrollmentYear());
        }
        
        wrapper.orderByDesc(Student::getCreatedAt);
        
        studentMapper.selectPage(page, wrapper);
        return PageResult.from(page);
    }
    
    /**
     * 获取学生详情
     */
    public Student getStudent(Long id) {
        Student student = studentMapper.selectById(id);
        if (student == null) {
            throw BusinessException.notFound("学生信息不存在");
        }
        return student;
    }
    
    /**
     * 创建学生信息
     */
    public Student createStudent(StudentRequest request, Long userId) {
        log.info("创建学生信息: studentNo={}, name={}", request.getStudentNo(), request.getName());
        
        // 检查学号是否已存在
        LambdaQueryWrapper<Student> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Student::getStudentNo, request.getStudentNo());
        if (studentMapper.selectCount(wrapper) > 0) {
            throw BusinessException.of(400, "学号已存在");
        }
        
        // 检查身份证号是否已存在
        wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Student::getIdCard, request.getIdCard());
        if (studentMapper.selectCount(wrapper) > 0) {
            throw BusinessException.of(400, "身份证号已存在");
        }
        
        Student student = new Student();
        BeanUtils.copyProperties(request, student);
        student.setStatus(StudentStatus.NOT_SUBMITTED.getCode());
        student.setCreatedBy(userId);
        student.setDeleted(0);
        
        studentMapper.insert(student);
        log.info("创建学生信息成功: id={}", student.getId());
        
        return student;
    }
    
    /**
     * 更新学生信息
     */
    public Student updateStudent(Long id, StudentRequest request) {
        log.info("更新学生信息: id={}", id);
        
        Student student = studentMapper.selectById(id);
        if (student == null) {
            throw BusinessException.notFound("学生信息不存在");
        }
        
        // 检查学号是否被其他人使用
        LambdaQueryWrapper<Student> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Student::getStudentNo, request.getStudentNo())
               .ne(Student::getId, id);
        if (studentMapper.selectCount(wrapper) > 0) {
            throw BusinessException.of(400, "学号已被其他学生使用");
        }
        
        // 检查身份证号是否被其他人使用
        wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Student::getIdCard, request.getIdCard())
               .ne(Student::getId, id);
        if (studentMapper.selectCount(wrapper) > 0) {
            throw BusinessException.of(400, "身份证号已被其他学生使用");
        }
        
        BeanUtils.copyProperties(request, student);
        studentMapper.updateById(student);
        
        log.info("更新学生信息成功: id={}", id);
        return student;
    }
    
    /**
     * 删除学生信息
     */
    public void deleteStudent(Long id) {
        log.info("删除学生信息: id={}", id);
        
        Student student = studentMapper.selectById(id);
        if (student == null) {
            throw BusinessException.notFound("学生信息不存在");
        }
        
        studentMapper.deleteById(id);
        log.info("删除学生信息成功: id={}", id);
    }
    
    /**
     * 获取统计数据
     */
    public java.util.Map<String, Object> getStatistics() {
        java.util.Map<String, Object> stats = new java.util.HashMap<>();
        
        // 总学生数
        long totalCount = studentMapper.selectCount(null);
        stats.put("totalCount", totalCount);
        
        // 待审核数
        LambdaQueryWrapper<Student> pendingWrapper = new LambdaQueryWrapper<>();
        pendingWrapper.eq(Student::getStatus, StudentStatus.PENDING.getCode());
        long pendingCount = studentMapper.selectCount(pendingWrapper);
        stats.put("pendingCount", pendingCount);

        // 已通过数
        LambdaQueryWrapper<Student> approvedWrapper = new LambdaQueryWrapper<>();
        approvedWrapper.eq(Student::getStatus, StudentStatus.APPROVED.getCode());
        long approvedCount = studentMapper.selectCount(approvedWrapper);
        stats.put("approvedCount", approvedCount);

        // 已退回数
        LambdaQueryWrapper<Student> rejectedWrapper = new LambdaQueryWrapper<>();
        rejectedWrapper.eq(Student::getStatus, StudentStatus.REJECTED.getCode());
        long rejectedCount = studentMapper.selectCount(rejectedWrapper);
        stats.put("rejectedCount", rejectedCount);
        
        return stats;
    }
}
