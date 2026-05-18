package com.student.collect.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.student.collect.entity.InfoSubmission;
import org.apache.ibatis.annotations.Mapper;

/**
 * 提交记录Mapper接口
 */
@Mapper
public interface SubmissionMapper extends BaseMapper<InfoSubmission> {
}
