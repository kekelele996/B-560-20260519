package com.student.collect.controller;

import com.student.collect.common.PageResult;
import com.student.collect.common.Result;
import com.student.collect.dto.ReviewRequest;
import com.student.collect.dto.SubmissionRequest;
import com.student.collect.entity.InfoSubmission;
import com.student.collect.service.SubmissionService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 提交记录控制器
 */
@RestController
@RequestMapping("/submissions")
public class SubmissionController {
    
    private static final Logger log = LoggerFactory.getLogger(SubmissionController.class);
    
    @Autowired
    private SubmissionService submissionService;
    
    /**
     * 分页查询提交记录
     */
    @GetMapping
    public Result<PageResult<InfoSubmission>> listSubmissions(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) Long templateId,
            @RequestParam(required = false) Integer status) {
        log.debug("查询提交记录: page={}, size={}, templateId={}, status={}", page, size, templateId, status);
        PageResult<InfoSubmission> pageResult = submissionService.listSubmissions(page, size, templateId, status);
        return Result.success(pageResult);
    }
    
    /**
     * 获取提交详情
     */
    @GetMapping("/{id}")
    public Result<InfoSubmission> getSubmission(@PathVariable Long id) {
        log.debug("获取提交详情: id={}", id);
        InfoSubmission submission = submissionService.getSubmission(id);
        return Result.success(submission);
    }
    
    /**
     * 创建提交
     */
    @PostMapping
    public Result<InfoSubmission> createSubmission(@Valid @RequestBody SubmissionRequest request) {
        log.info("创建提交: templateId={}, studentId={}", request.getTemplateId(), request.getStudentId());
        InfoSubmission submission = submissionService.createSubmission(request);
        return Result.success("提交成功", submission);
    }
    
    /**
     * 审核提交
     */
    @PutMapping("/{id}/review")
    public Result<InfoSubmission> reviewSubmission(
            @PathVariable Long id,
            @Valid @RequestBody ReviewRequest request,
            HttpServletRequest httpRequest) {
        Long userId = (Long) httpRequest.getAttribute("userId");
        log.info("审核提交: id={}, status={}", id, request.getStatus());
        InfoSubmission submission = submissionService.reviewSubmission(id, request, userId);
        return Result.success("审核成功", submission);
    }
}
