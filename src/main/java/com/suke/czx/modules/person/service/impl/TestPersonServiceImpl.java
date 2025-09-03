package com.suke.czx.modules.person.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import com.suke.czx.modules.person.mapper.TestPersonMapper;
import com.suke.czx.modules.person.entity.TestPerson;
import com.suke.czx.modules.person.service.TestPersonService;


/**
 * 人员表
 *
 * @author cs
 * @email 1299492720@qq.com
 * @date 2023-09-11 15:21:11
 */
@Service
public class TestPersonServiceImpl extends ServiceImpl<TestPersonMapper, TestPerson> implements TestPersonService {
	
}
