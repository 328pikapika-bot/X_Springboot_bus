package com.suke.czx.modules.person.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.suke.czx.modules.person.entity.TestPerson;
import com.suke.czx.modules.person.mapper.TestPersonMapper;
import com.suke.czx.modules.person.service.TestPersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.suke.czx.common.utils.MPPageConvert;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.ByteArrayOutputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

@Service
public class TestPersonServiceImpl
        extends ServiceImpl<TestPersonMapper, TestPerson>
        implements TestPersonService {

    @Autowired
    protected MPPageConvert mpPageConvert;

    private static final String GITHUB_PAGES_URL =
            "https://chenshuanggithub.github.io/cs.github.io/index.html";

    @Override
    public Map<String, String> generatePersonQrCode(TestPerson person) throws Exception {

        String personLink = buildPersonLink(person);

        Map<EncodeHintType, Object> hints = new HashMap<>();
        hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M);
        hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
        hints.put(EncodeHintType.MARGIN, 1);

        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(
                personLink,
                BarcodeFormat.QR_CODE,
                400,
                400,
                hints
        );

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream);

        String base64Image = Base64.getEncoder()
                .encodeToString(outputStream.toByteArray());

        Map<String, String> result = new HashMap<>();
        result.put("qrCode", "data:image/png;base64," + base64Image);
        result.put("personLink", personLink);

        return result;
    }

    @Override
    public IPage<TestPerson> pagePerson(Map<String, Object> params) {
        QueryWrapper<TestPerson> wrapper = new QueryWrapper<>();
        return this.page(mpPageConvert.pageParamConvert(params), wrapper);
    }


    /**
     * 构建 GitHub Pages 链接
     */
    private String buildPersonLink(TestPerson person) throws Exception {
        StringBuilder params = new StringBuilder();
        params.append("?name=").append(encode(person.getName()));
        params.append("&age=").append(person.getAge() != null ? person.getAge() : "");
        params.append("&address=").append(encode(person.getAdress()));
        params.append("&info=").append(encode(person.getInfo()));
        return GITHUB_PAGES_URL + params;
    }

    private String encode(String value) throws Exception {
        return URLEncoder.encode(value != null ? value : "", StandardCharsets.UTF_8.name());
    }
}
