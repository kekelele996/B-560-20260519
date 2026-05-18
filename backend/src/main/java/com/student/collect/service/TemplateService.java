package com.student.collect.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.student.collect.common.PageResult;
import com.student.collect.dto.TemplateRequest;
import com.student.collect.entity.InfoTemplate;
import com.student.collect.exception.BusinessException;
import com.student.collect.mapper.TemplateMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 信息模板服务
 */
@Service
public class TemplateService {
    
    private static final Logger log = LoggerFactory.getLogger(TemplateService.class);
    
    @Autowired
    private TemplateMapper templateMapper;
    
    /**
     * 分页查询模板列表
     */
    public PageResult<InfoTemplate> listTemplates(Integer page, Integer size) {
        log.debug("查询模板列表: page={}, size={}", page, size);
        
        Page<InfoTemplate> pageObj = new Page<>(page, size);
        LambdaQueryWrapper<InfoTemplate> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(InfoTemplate::getCreatedAt);
        
        templateMapper.selectPage(pageObj, wrapper);
        return PageResult.from(pageObj);
    }
    
    /**
     * 获取所有启用的模板
     */
    public List<InfoTemplate> getActiveTemplates() {
        LambdaQueryWrapper<InfoTemplate> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(InfoTemplate::getStatus, 1)
               .le(InfoTemplate::getStartTime, LocalDateTime.now())
               .ge(InfoTemplate::getEndTime, LocalDateTime.now())
               .orderByDesc(InfoTemplate::getCreatedAt);
        return templateMapper.selectList(wrapper);
    }
    
    /**
     * 获取模板详情
     */
    public InfoTemplate getTemplate(Long id) {
        InfoTemplate template = templateMapper.selectById(id);
        if (template == null) {
            throw BusinessException.notFound("模板不存在");
        }
        return template;
    }
    
    /**
     * 创建模板
     */
    public InfoTemplate createTemplate(TemplateRequest request, Long userId) {
        log.info("创建模板: name={}", request.getName());
        
        InfoTemplate template = new InfoTemplate();
        BeanUtils.copyProperties(request, template);
        template.setCreatedBy(userId);
        template.setDeleted(0);
        
        templateMapper.insert(template);
        log.info("创建模板成功: id={}", template.getId());
        
        return template;
    }
    
    /**
     * 更新模板
     */
    public InfoTemplate updateTemplate(Long id, TemplateRequest request) {
        log.info("更新模板: id={}", id);
        
        InfoTemplate template = templateMapper.selectById(id);
        if (template == null) {
            throw BusinessException.notFound("模板不存在");
        }
        
        BeanUtils.copyProperties(request, template);
        templateMapper.updateById(template);
        
        log.info("更新模板成功: id={}", id);
        return template;
    }
    
    /**
     * 删除模板
     */
    public void deleteTemplate(Long id) {
        log.info("删除模板: id={}", id);
        
        InfoTemplate template = templateMapper.selectById(id);
        if (template == null) {
            throw BusinessException.notFound("模板不存在");
        }
        
        templateMapper.deleteById(id);
        log.info("删除模板成功: id={}", id);
    }
    
    /**
     * 切换模板状态
     */
    public void toggleStatus(Long id) {
        log.info("切换模板状态: id={}", id);
        
        InfoTemplate template = templateMapper.selectById(id);
        if (template == null) {
            throw BusinessException.notFound("模板不存在");
        }
        
        template.setStatus(template.getStatus() == 1 ? 0 : 1);
        templateMapper.updateById(template);
        
        log.info("切换模板状态成功: id={}, status={}", id, template.getStatus());
    }
}
