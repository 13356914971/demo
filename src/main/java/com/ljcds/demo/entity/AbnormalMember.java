package com.ljcds.demo.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @类名 AbnormalMember
 * @描述 异常会员
 * @作者 syn
 * @创建日期 2024/6/20 0020 10:21
 * @版本号 1.0
 * @参考地址
 **/
@Data
public class AbnormalMember {
    private String cType;

    private Integer abnormalQty;

    private BigDecimal proportion;
}
 