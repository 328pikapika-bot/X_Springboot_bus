package com.suke.czx.modules.apk.vo;

import lombok.Data;

@Data
public class ApkPageQuery {

    private Integer pageNum = 1;
    private Integer pageSize = 10;

    private String apkName;
    private String version;
    private Integer status;
}
