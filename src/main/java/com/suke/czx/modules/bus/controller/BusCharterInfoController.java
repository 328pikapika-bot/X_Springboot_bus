package com.suke.czx.modules.bus.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.suke.czx.modules.bus.entity.BusCharterInfo;
import com.suke.czx.modules.bus.service.BusCharterInfoService;
import com.suke.czx.modules.person.entity.TestPerson;
import com.suke.zhjg.common.autofull.util.R;
import com.suke.czx.common.annotation.AuthIgnore;
import com.suke.czx.common.annotation.SysLog;
import com.suke.czx.common.base.AbstractController;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/bus/busCharterInfo")
@Api(value = "BusCharterInfoController", tags = "包车标志牌信息表")
@AllArgsConstructor
public class BusCharterInfoController extends AbstractController {

    private final BusCharterInfoService busCharterInfoService;

    @ApiOperation(value = "根据ID获取包车信息")
    @GetMapping("/getInfoById/{id}")
    @AuthIgnore
    public R getInfoById(@PathVariable String id) {
        BusCharterInfo info = busCharterInfoService.getInfoById(id);
        if (info == null) {
            return R.error("未找到对应ID的包车信息");
        }
        return R.ok().setData(info);
    }

    @ApiOperation(value = "包车标志牌信息表列表")
    @GetMapping("/list")
    public R list(@RequestParam Map<String, Object> params) {
        IPage<BusCharterInfo> listPage = busCharterInfoService.pageList(params);
        return R.ok().setData(listPage);
    }

    @ApiOperation(value = "新增包车标志牌信息表数据")
    @SysLog("新增包车标志牌信息表数据")
    @PostMapping("/save")
    public R save(@RequestBody BusCharterInfo info) {
        busCharterInfoService.saveBusCharterInfo(info);
        return R.ok();
    }

    @ApiOperation(value = "修改包车标志牌信息表数据")
    @SysLog("修改包车标志牌信息表数据")
    @PostMapping("/update")
    public R update(@RequestBody BusCharterInfo info) {
        busCharterInfoService.updateBusCharterInfo(info);
        return R.ok();
    }

    @ApiOperation(value = "删除包车标志牌信息表数据")
    @SysLog("删除包车标志牌信息表数据")
    @PostMapping("/delete")
    public R delete(@RequestBody BusCharterInfo info) {
        busCharterInfoService.deleteBusCharterInfo(info.getId());
        return R.ok();
    }

    @ApiOperation(value = "生成包车信息二维码包含图标")
    @PostMapping("/generateQrCode")
    public R generateQrCode(@RequestBody BusCharterInfo info) {
        try {
            String base64 = busCharterInfoService.generateQrCodeBase64(info, true);
            return R.ok()
                    .put("qrCode", "data:image/png;base64," + base64)
                    .put("charterLink", busCharterInfoService.generateQrCodeBase64(info, false)); // 返回链接同样可复用
        } catch (Exception e) {
            return R.error("生成二维码失败: " + e.getMessage());
        }
    }

    @ApiOperation(value = "生成不带图标二维码（仅含链接）")
    @PostMapping("/generateQrCodeNotImg")
    public R generateQrCodeNotImg(@RequestBody BusCharterInfo info) {
        try {
            String base64 = busCharterInfoService.generateQrCodeBase64(info, false);
            return R.ok()
                    .put("qrCode", "data:image/png;base64," + base64)
                    .put("charterLink", busCharterInfoService.generateQrCodeBase64(info, false));
        } catch (Exception e) {
            return R.error("生成二维码失败: " + e.getMessage());
        }
    }
}
