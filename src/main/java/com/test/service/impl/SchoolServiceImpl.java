package com.test.service.impl;

import com.test.entity.School;
import com.test.mapper.SchoolMapper;
import com.test.service.ISchoolService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 校区表 服务实现类
 * </p>
 *
 * @author xiaoyan
 * @since 2026-08-27
 */
@Service
public class SchoolServiceImpl extends ServiceImpl<SchoolMapper, School> implements ISchoolService {

}
