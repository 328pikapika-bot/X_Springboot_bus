package com.suke.czx.modules.uitl;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.common.BitMatrix;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Base64;
import java.util.HashMap;
import org.springframework.core.io.ClassPathResource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class QrCodeUtil {

    private static final Logger logger = LoggerFactory.getLogger(QrCodeUtil.class);

    /**
     * 生成二维码 Base64
     * @param content 链接内容
     * @param iconPath classpath 图标路径, null 不叠加
     * @param size 二维码尺寸
     */
    public static String generateQrCodeBase64(String content, String iconPath, int size) throws Exception {
        HashMap<EncodeHintType, Object> hints = new HashMap<>();
        hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
        hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
        hints.put(EncodeHintType.MARGIN, 1);

        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(content, BarcodeFormat.QR_CODE, size, size, hints);

        BufferedImage qrImage = createQrImage(bitMatrix);

        if (iconPath != null) {
            BufferedImage icon = loadIcon(iconPath);
            if (icon != null) {
                Image scaledIcon = icon.getScaledInstance(size / 5, size / 5, Image.SCALE_SMOOTH);
                Graphics2D g = qrImage.createGraphics();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int x = (qrImage.getWidth() - scaledIcon.getWidth(null)) / 2;
                int y = (qrImage.getHeight() - scaledIcon.getHeight(null)) / 2;
                g.drawImage(scaledIcon, x, y, null);
                g.dispose();
            }
        }

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        ImageIO.write(qrImage, "PNG", outputStream);
        return Base64.getEncoder().encodeToString(outputStream.toByteArray());
    }

    private static BufferedImage createQrImage(BitMatrix bitMatrix) {
        int width = bitMatrix.getWidth();
        int height = bitMatrix.getHeight();
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                int color = bitMatrix.get(x, y) ? 0xFF000000 : 0xFFFFFFFF;
                image.setRGB(x, y, color);
            }
        }
        return image;
    }

    private static BufferedImage loadIcon(String iconPath) {
        try {
            ClassPathResource resource = new ClassPathResource(iconPath);
            InputStream iconStream = resource.getInputStream();
            return ImageIO.read(iconStream);
        } catch (Exception e) {
            logger.warn("加载二维码图标失败: {}", iconPath, e);
        }
        return null;
    }
}
