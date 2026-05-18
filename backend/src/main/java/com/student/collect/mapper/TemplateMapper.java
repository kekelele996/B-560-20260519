package com.student.collect.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.student.collect.entity.InfoTemplate;
import org.apache.ibatis.annotations.Mapper;

/**
 * 信息模板Mapper接口
 */
@Mapper
public interface TemplateMapper extends BaseMapper<InfoTemplate> {
}
