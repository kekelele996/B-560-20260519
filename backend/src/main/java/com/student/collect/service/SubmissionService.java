package com.student.collect.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.student.collect.common.PageResult;
import com.student.collect.dto.ReviewRequest;
import com.student.collect.dto.SubmissionRequest;
import com.student.collect.entity.InfoSubmission;
import com.student.collect.entity.InfoTemplate;
import com.student.collect.entity.Student;
import com.student.collect.enums.SubmissionStatus;
import com.student.collect.exception.BusinessException;
import com.student.collect.mapper.SubmissionMapper;
import com.student.collect.mapper.StudentMapper;
import com.student.collect.mapper.TemplateMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * 提交记录服务
 */
@Service
public class SubmissionService {
    
    private static final Logger log = LoggerFactory.getLogger(SubmissionService.class);
    
    @Autowired
    private SubmissionMapper submissionMapper;
    
    @Autowired
    private TemplateMapper templateMapper;
    
    @Autowired
    private StudentMapper studentMapper;
    
    /**
     * 分页查询提交记录
     */
    public PageResult<InfoSubmission> listSubmissions(Integer page, Integer size, Long templateId, Integer status) {
        log.debug("查询提交记录: page={}, size={}, templateId={}, status={}", page, size, templateId, status);
        
        Page<InfoSubmission> pageObj = new Page<>(page, size);
        LambdaQueryWrapper<InfoSubmission> wrapper = new LambdaQueryWrapper<>();
        
        if (templateId != null) {
            wrapper.eq(InfoSubmission::getTemplateId, templateId);
        }
        if (status != null) {
            wrapper.eq(InfoSubmission::getStatus, status);
        }
        
        wrapper.orderByDesc(InfoSubmission::getSubmittedAt);
        
        submissionMapper.selectPage(pageObj, wrapper);
        return PageResult.from(pageObj);
    }
    
    /**
     * 获取提交详情
     */
    public InfoSubmission getSubmission(Long id) {
        InfoSubmission submission = submissionMapper.selectById(id);
        if (submission == null) {
            throw BusinessException.notFound("提交记录不存在");
        }
        return submission;
    }
    
    /**
     * 创建提交
     */
    @Transactional
    public InfoSubmission createSubmission(SubmissionRequest request) {
        log.info("创建提交: templateId={}, studentId={}", request.getTemplateId(), request.getStudentId());
        
        // 验证模板是否存在且有效
        InfoTemplate template = templateMapper.selectById(request.getTemplateId());
        if (template == null) {
            throw BusinessException.notFound("模板不存在");
        }
        if (template.getStatus() != 1) {
            throw BusinessException.of(400, "模板未启用");
        }
        
        // 验证学生是否存在
        Student student = studentMapper.selectById(request.getStudentId());
        if (student == null) {
            throw BusinessException.notFound("学生不存在");
        }
        
        // 检查是否已提交过
        LambdaQueryWrapper<InfoSubmission> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(InfoSubmission::getTemplateId, request.getTemplateId())
               .eq(InfoSubmission::getStudentId, request.getStudentId());
        if (submissionMapper.selectCount(wrapper) > 0) {
            throw BusinessException.of(400, "该学生已提交过此模板");
        }
        
        InfoSubmission submission = new InfoSubmission();
        submission.setTemplateId(request.getTemplateId());
        submission.setStudentId(request.getStudentId());
        submission.setSubmittedData(request.getSubmittedData());
        submission.setStatus(SubmissionStatus.PENDING.getCode());
        submission.setSubmittedAt(LocalDateTime.now());
        submission.setDeleted(0);

        submissionMapper.insert(submission);

        // 更新学生状态为待审核
        student.setStatus(SubmissionStatus.PENDING.toStudentStatus().getCode());
        studentMapper.updateById(student);
        
        log.info("创建提交成功: id={}", submission.getId());
        return submission;
    }
    
    /**
     * 审核提交
     */
    @Transactional
    public InfoSubmission reviewSubmission(Long id, ReviewRequest request, Long reviewerId) {
        log.info("审核提交: id={}, status={}", id, request.getStatus());
        
        InfoSubmission submission = submissionMapper.selectById(id);
        if (submission == null) {
            throw BusinessException.notFound("提交记录不存在");
        }
        
        submission.setStatus(request.getStatus());
        submission.setReviewComment(request.getReviewComment());
        submission.setReviewedBy(reviewerId);
        submission.setReviewedAt(LocalDateTime.now());
        
        submissionMapper.updateById(submission);
        
        // 更新学生状态
        Student student = studentMapper.selectById(submission.getStudentId());
        if (student != null) {
            SubmissionStatus submissionStatus = SubmissionStatus.fromCode(request.getStatus());
            if (submissionStatus != null) {
                student.setStatus(submissionStatus.toStudentStatus().getCode());
                studentMapper.updateById(student);
            }
        }
        
        log.info("审核提交成功: id={}, status={}", id, request.getStatus());
        return submission;
    }
}
