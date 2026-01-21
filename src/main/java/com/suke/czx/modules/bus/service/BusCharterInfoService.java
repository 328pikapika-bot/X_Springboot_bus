package com.suke.czx.modules.bus.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.suke.czx.modules.bus.entity.BusCharterInfo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.suke.czx.modules.person.entity.TestPerson;

import java.util.Map;

public interface BusCharterInfoService extends IService<BusCharterInfo> {

    BusCharterInfo getInfoById(String id);

    void saveBusCharterInfo(BusCharterInfo info);

    void updateBusCharterInfo(BusCharterInfo info);

    void deleteBusCharterInfo(String id);

    /**
     * 生成二维码 Base64
     * @param info 包车信息
     * @param withIcon 是否叠加图标
     */
    String generateQrCodeBase64(BusCharterInfo info, boolean withIcon) throws Exception;

    /**
     * 分页查询
     */
    IPage<BusCharterInfo> pageList(Map<String, Object> params);
}
