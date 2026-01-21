package com.suke.czx.modules.bus.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.suke.czx.common.utils.MPPageConvert;
import com.suke.czx.modules.bus.mapper.BusCharterInfoMapper;
import com.suke.czx.modules.bus.entity.BusCharterInfo;
import com.suke.czx.modules.bus.service.BusCharterInfoService;
import com.suke.czx.modules.uitl.QrCodeUtil;
import com.suke.czx.modules.person.entity.TestPerson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

@Service
public class BusCharterInfoServiceImpl extends ServiceImpl<BusCharterInfoMapper, BusCharterInfo> implements BusCharterInfoService {

    @Autowired
    protected MPPageConvert mpPageConvert;

    @Override
    public BusCharterInfo getInfoById(String id) {
        return super.getById(id);
    }

    @Override
    public IPage<BusCharterInfo> pageList(Map<String, Object> params) {
        QueryWrapper<BusCharterInfo> wrapper = new QueryWrapper<>();
        return this.page(mpPageConvert.pageParamConvert(params), wrapper);
    }

    @Override
    public void saveBusCharterInfo(BusCharterInfo info) {
        super.save(info);
    }

    @Override
    public void updateBusCharterInfo(BusCharterInfo info) {
        super.updateById(info);
    }

    @Override
    public void deleteBusCharterInfo(String id) {
        super.removeById(id);
    }

    @Override
    public String generateQrCodeBase64(BusCharterInfo info, boolean withIcon) throws Exception {
        String link = generateLink(info);
        String iconPath = withIcon ? "icons/logo.png" : null;
        return QrCodeUtil.generateQrCodeBase64(link, iconPath, 400);
    }

    /**
     * 生成前端链接
     */
    private String generateLink(BusCharterInfo info) throws Exception {
        String encodedId = URLEncoder.encode(info.getId(), StandardCharsets.UTF_8.name());
        if ("0".equals(info.getReserved2())) {
            return "/bus/charter/in?id=" + encodedId;
        } else {
            return "/bus/charter/out?id=" + encodedId;
        }
    }
}
