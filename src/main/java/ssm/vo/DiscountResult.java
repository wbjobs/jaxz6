package ssm.vo;

import ssm.entity.DiscountRule;

/**
 * 折扣计算结果: 下单/购物车展示时使用。
 * 没有匹配到任何规则时: discount=0, finalTotal=originalTotal, rule=null。
 */
public class DiscountResult {
    private double originalTotal;   // 折前原价
    private double discount;        // 优惠金额
    private double finalTotal;      // 折后实付
    private String discountName;    // 命中的规则名(无则 null)
    private DiscountRule rule;      // 命中的规则(无则 null)

    public double getOriginalTotal() {
        return originalTotal;
    }

    public void setOriginalTotal(double originalTotal) {
        this.originalTotal = originalTotal;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getFinalTotal() {
        return finalTotal;
    }

    public void setFinalTotal(double finalTotal) {
        this.finalTotal = finalTotal;
    }

    public String getDiscountName() {
        return discountName;
    }

    public void setDiscountName(String discountName) {
        this.discountName = discountName;
    }

    public DiscountRule getRule() {
        return rule;
    }

    public void setRule(DiscountRule rule) {
        this.rule = rule;
    }
}
