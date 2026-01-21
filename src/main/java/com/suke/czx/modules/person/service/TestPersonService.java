package com.suke.czx.modules.person.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.suke.czx.modules.person.entity.TestPerson;

import java.util.Map;

public interface TestPersonService extends IService<TestPerson> {

    /**
     * 生成人员二维码（Base64）
     */
    Map<String, String> generatePersonQrCode(TestPerson person) throws Exception;

    /**
     * 分页查询人员
     */
    IPage<TestPerson> pagePerson(Map<String, Object> params);
}
