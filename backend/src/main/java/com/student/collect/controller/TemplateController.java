package com.student.collect.controller;

import com.student.collect.common.PageResult;
import com.student.collect.common.Result;
import com.student.collect.dto.TemplateRequest;
import com.student.collect.entity.InfoTemplate;
import com.student.collect.service.TemplateService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 模板控制器
 */
@RestController
@RequestMapping("/templates")
public class TemplateController {
    
    private static final Logger log = LoggerFactory.getLogger(TemplateController.class);
    
    @Autowired
    private TemplateService templateService;
    
    /**
     * 分页查询模板列表
     */
    @GetMapping
    public Result<PageResult<InfoTemplate>> listTemplates(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        log.debug("查询模板列表: page={}, size={}", page, size);
        PageResult<InfoTemplate> pageResult = templateService.listTemplates(page, size);
        return Result.success(pageResult);
    }
    
    /**
     * 获取所有启用的模板
     */
    @GetMapping("/active")
    public Result<List<InfoTemplate>> getActiveTemplates() {
        log.debug("获取启用的模板列表");
        List<InfoTemplate> templates = templateService.getActiveTemplates();
        return Result.success(templates);
    }
    
    /**
     * 获取模板详情
     */
    @GetMapping("/{id}")
    public Result<InfoTemplate> getTemplate(@PathVariable Long id) {
        log.debug("获取模板详情: id={}", id);
        InfoTemplate template = templateService.getTemplate(id);
        return Result.success(template);
    }
    
    /**
     * 创建模板
     */
    @PostMapping
    public Result<InfoTemplate> createTemplate(@Valid @RequestBody TemplateRequest request, HttpServletRequest httpRequest) {
        Long userId = (Long) httpRequest.getAttribute("userId");
        log.info("创建模板: name={}", request.getName());
        InfoTemplate template = templateService.createTemplate(request, userId);
        return Result.success("创建成功", template);
    }
    
    /**
     * 更新模板
     */
    @PutMapping("/{id}")
    public Result<InfoTemplate> updateTemplate(@PathVariable Long id, @Valid @RequestBody TemplateRequest request) {
        log.info("更新模板: id={}", id);
        InfoTemplate template = templateService.updateTemplate(id, request);
        return Result.success("更新成功", template);
    }
    
    /**
     * 删除模板
     */
    @DeleteMapping("/{id}")
    public Result<Void> deleteTemplate(@PathVariable Long id) {
        log.info("删除模板: id={}", id);
        templateService.deleteTemplate(id);
        return Result.success("删除成功", null);
    }
    
    /**
     * 切换模板状态
     */
    @PutMapping("/{id}/toggle")
    public Result<Void> toggleStatus(@PathVariable Long id) {
        log.info("切换模板状态: id={}", id);
        templateService.toggleStatus(id);
        return Result.success("状态切换成功", null);
    }
}
