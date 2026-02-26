package com.ljcds.demo.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @类名 WxBill
 * @描述 微信账单信息
 * @作者 syn
 * @创建日期 2024/3/28 0028 8:24
 * @版本号 1.0
 * @参考地址
 **/
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class WxBill {
    private String tradingHour;//交易时间
    private String officialAccountId;//公众账号ID
    private String mchid;//商户号
    private String subMchid;//子商户号
    private String deviceNumber;//设备号
    private String wxOrderNo;//微信订单号
    private String merchantOrderNo;//商户订单号
    private String userId;//用户标识
    private String tradeType;//交易类型
    private String tradeStatus;//交易状态
    private String payBank;//付款银行
    private String currencyType;//货币种类
    private String totalFee;//总金额
    private String couponFee;//代金券或立减优惠金额
    private String wxRefundNo;//微信退款单号
    private String merchantRefundNo;//商户退款单号
    private String refundFee;//退款金额
    private String couponRefundFee;//代金券或立减优惠退款金额
    private String refundType;//退款类型
    private String refundStatus;//退款状态
    private String goodsName;//商品名称
    private String attach;//商户数据包
    private String serviceCharge;//手续费
    private String rate;//费率
    private String ybPayForRollver;//医保支付流水
    private String hospitalOrderNo;//医院订单号
    private String ybBusinessForRollver;//医保业务流水号
    private String ybBusinessDocumentNumber;//医保业务单据号
    private String medicalRefundForRollver;//医疗机构退款流水号
    private String ybCancelForRollver;//医保撤销流水号
    private String ybCancelDocumentNumber;//医保撤销单据号
    private String ybOrganizationCode;//医疗机构编码
    private String ybExternalPaySettleTime;//医保外部交易支付结算成功时间
    private String ybPayForAmount;//医保支付资金
    private String ybSelfPayForAmount;//医保自费资金
    private String ybTotalPayForAmount;//医保总交易金额
    private String cancelForAmount;//撤销金额
    private String ybExternalCancelSettleTime;//医保外部撤销成功时间
    private String hospitalName;//医院名称
    private String orderPayType;//订单支付类型
    private String allowPreSettleFeeChange;//是否允许预结算费用发生变化
    private String orderPayWay;//订单支付方式
    private String orderNo;//订单号
    private String refundOrderNo;//退款订单号
    private String orderTime;//订单下单时间
    private String orderStatus;//订单状态
    private String orderSelfPayForAmount;//订单自费金额
    private String orderYbAmount;//订单医保金额
    private String orderTotalAmount; //订单总金额
    private String wxybPayOrderNo;//微信医保支付总单号
    private String wxybPayRefundOrderNo;//微信医保支付退款总单号
    private String isYbReconciliation; //是否已进行医保对账
    private String ybPersonalAmount; //医保个账金额
    private String ybtcAmount;//医保统筹金额
    private String ybOtherAmount;//医保其他金额
    private String systemReferenceNumber;//系统参考号
    private String ybPersonalRefundAmount;//医保个账金额退款金额
    private String ybtcRefundAmount; //医保统筹退款金额
}
 