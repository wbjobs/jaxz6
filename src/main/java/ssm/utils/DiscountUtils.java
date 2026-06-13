package ssm.utils;

import ssm.entity.DiscountRule;
import ssm.vo.Cart;
import ssm.vo.CartItem;

import java.util.List;
import java.util.Map;

public class DiscountUtils {

    /**
     * 根据购物车和活跃折扣规则，计算最优折扣
     * @param cart 购物车
     * @param activeRules 当前活跃的折扣规则列表
     * @return 折扣结果，无匹配规则时返回 null
     */
    public static DiscountResult calculateBestDiscount(Cart cart, List<DiscountRule> activeRules) {
        double originalTotal = cart.getTotal();
        double bestSavings = 0.0;
        DiscountRule bestRule = null;

        for (DiscountRule rule : activeRules) {
            double applicableTotal;

            if (rule.getCategory_id() != null && !rule.getCategory_id().isEmpty()) {
                // 分类折扣：只计算该分类商品的小计
                applicableTotal = 0.0;
                for (Map.Entry<String, CartItem> entry : cart.getCartItems().entrySet()) {
                    CartItem item = entry.getValue();
                    String productCid = item.getProductVo().getCid();
                    if (rule.getCategory_id().equals(productCid)) {
                        applicableTotal += item.getSubTotal();
                    }
                }
            } else {
                // 全场折扣：使用购物车总价
                applicableTotal = originalTotal;
            }

            // 检查是否达到最低消费门槛
            if (applicableTotal < rule.getMin_purchase()) {
                continue;
            }

            // 计算优惠金额
            double savings;
            if (rule.getType() == 1) {
                // 满减：直接减免固定金额
                savings = rule.getDiscount_value();
            } else {
                // 打折：savings = 适用金额 × (1 - 折扣率)
                savings = applicableTotal * (1.0 - rule.getDiscount_value());
            }

            if (savings > bestSavings) {
                bestSavings = savings;
                bestRule = rule;
            }
        }

        if (bestRule == null) {
            return null;
        }

        DiscountResult result = new DiscountResult();
        result.setOriginalTotal(originalTotal);
        result.setDiscountAmount(bestSavings);
        result.setDiscountRuleId(bestRule.getRule_id());
        return result;
    }
}
