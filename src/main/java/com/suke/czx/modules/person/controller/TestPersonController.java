package com.suke.czx.modules.person.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.suke.czx.common.base.AbstractController;
import com.suke.czx.modules.person.entity.TestPerson;
import com.suke.czx.modules.person.service.TestPersonService;
import com.suke.zhjg.common.autofull.util.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@AllArgsConstructor
@RequestMapping("/person/person")
@Api(value = "TestPersonController", tags = "人员表")
public class TestPersonController extends AbstractController {

    private final TestPersonService testPersonService;

    /**
     * 生成人员二维码
     */
    @ApiOperation(value = "生成人员二维码")
    @PostMapping("/generateQrCode")
    public R generateQrCode(@RequestBody TestPerson testPerson) {
        try {
            Map<String, String> result = testPersonService.generatePersonQrCode(testPerson);
            return R.ok()
                    .put("qrCode", result.get("qrCode"))
                    .put("personLink", result.get("personLink"));
        } catch (Exception e) {
            return R.error("生成二维码失败: " + e.getMessage());
        }
    }

    @GetMapping("/list")
    public R list(@RequestParam Map<String, Object> params) {
        IPage<TestPerson> listPage = testPersonService.pagePerson(params);
        return R.ok().setData(listPage);
    }

    @PostMapping("/save")
    public R save(@RequestBody TestPerson testPerson) {
        testPersonService.save(testPerson);
        return R.ok().setData(testPerson);
    }

    @PostMapping("/update")
    public R update(@RequestBody TestPerson testPerson) {
        testPersonService.updateById(testPerson);
        return R.ok();
    }

    @DeleteMapping("/delete")
    public R delete(@RequestBody TestPerson testPerson) {
        testPersonService.removeById(testPerson.getId());
        return R.ok();
    }
}
