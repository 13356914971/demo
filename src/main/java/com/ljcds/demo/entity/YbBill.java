package com.ljcds.demo.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @类名 YbBill
 * @描述 医保账单信息
 * @作者 syn
 * @创建日期 2024/3/29 0029 8:03
 * @版本号 1.0
 * @参考地址
 **/
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class YbBill {
    private String setlTime;//结算时间yyyy-MM-ddHH:mm:ss
    private String medType;//医疗类别
    private String userName;//姓名
    private String idNo;//身份证号
    private String insuplcAdmdvs;//参保地
    private BigDecimal medfeeSumamt;//医疗费用总额
    private BigDecimal hospPartAmt;//医院负担金额
    private BigDecimal psnPartAmt;//个人负担总金额
    private BigDecimal acctPay;//个人账户支付金额
    private BigDecimal psnCashPay;//个人现金支出
    private BigDecimal acctMulaidPay;//个人账户共济支付金额
    private BigDecimal fundPaySumamt;//基金支付总额
    private BigDecimal hifpPay;//基本医疗保险统筹基金支出
    private BigDecimal cvlservPay;//公务员医疗补助资金支出
    private BigDecimal hifesPay;//企业补充医疗保险基金支出
    private BigDecimal hifmiPay;//居民大病保险资金支出
    private BigDecimal hifobPay;//职工大额医疗费用补助基金支出
    private BigDecimal mafPay;//医疗救助基金支出
    private BigDecimal othPay;//其他支出
    private BigDecimal inscpScpAmt;//符合政策范围金额
    private BigDecimal fulamtOwnpayAmt;//全自费金额
    private BigDecimal overlmtSelfpay;//超限价金额
    private BigDecimal preselfpayAmt;//先行自付金额
    private BigDecimal actPayDedc;//实际支付起付线
    private BigDecimal poolPropSelfpay;//基本医疗保险统筹基金支付比例
    private String setlId;//结算ID
    private String payOrdId;//中台订单号
    private String medOrgOrd;//机构订单号
    private String orgNo;//机构编号
    private String orgArea;//院区标识
    private String scene;//场景 参见字典表-场景
    private String medinsSetlId;//医药机构结算ID
}
 