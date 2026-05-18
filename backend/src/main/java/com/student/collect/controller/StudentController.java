package com.student.collect.controller;

import com.student.collect.common.PageResult;
import com.student.collect.common.Result;
import com.student.collect.dto.StudentQueryRequest;
import com.student.collect.dto.StudentRequest;
import com.student.collect.entity.Student;
import com.student.collect.service.StudentService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 学生信息控制器
 */
@RestController
@RequestMapping("/students")
public class StudentController {
    
    private static final Logger log = LoggerFactory.getLogger(StudentController.class);
    
    @Autowired
    private StudentService studentService;
    
    /**
     * 分页查询学生列表
     */
    @GetMapping
    public Result<PageResult<Student>> listStudents(StudentQueryRequest query) {
        log.debug("查询学生列表: {}", query);
        PageResult<Student> page = studentService.listStudents(query);
        return Result.success(page);
    }
    
    /**
     * 获取学生详情
     */
    @GetMapping("/{id}")
    public Result<Student> getStudent(@PathVariable Long id) {
        log.debug("获取学生详情: id={}", id);
        Student student = studentService.getStudent(id);
        return Result.success(student);
    }
    
    /**
     * 创建学生信息
     */
    @PostMapping
    public Result<Student> createStudent(@Valid @RequestBody StudentRequest request, HttpServletRequest httpRequest) {
        Long userId = (Long) httpRequest.getAttribute("userId");
        log.info("创建学生信息: studentNo={}", request.getStudentNo());
        Student student = studentService.createStudent(request, userId);
        return Result.success("创建成功", student);
    }
    
    /**
     * 更新学生信息
     */
    @PutMapping("/{id}")
    public Result<Student> updateStudent(@PathVariable Long id, @Valid @RequestBody StudentRequest request) {
        log.info("更新学生信息: id={}", id);
        Student student = studentService.updateStudent(id, request);
        return Result.success("更新成功", student);
    }
    
    /**
     * 删除学生信息
     */
    @DeleteMapping("/{id}")
    public Result<Void> deleteStudent(@PathVariable Long id) {
        log.info("删除学生信息: id={}", id);
        studentService.deleteStudent(id);
        return Result.success("删除成功", null);
    }
    
    /**
     * 获取统计数据
     */
    @GetMapping("/statistics")
    public Result<Map<String, Object>> getStatistics() {
        log.debug("获取统计数据");
        Map<String, Object> stats = studentService.getStatistics();
        return Result.success(stats);
    }
}
