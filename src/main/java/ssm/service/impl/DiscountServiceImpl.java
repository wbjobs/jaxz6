package ssm.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ssm.entity.DiscountRule;
import ssm.service.AdminDiscountService;
import ssm.service.DiscountService;
import ssm.vo.Cart;
import ssm.vo.CartItem;
import ssm.vo.DiscountResult;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class DiscountServiceImpl implements DiscountService {

    // 运行时复用后台的查询, 避免重复 SQL
    @Autowired
    AdminDiscountService adminDiscountService;

    @Override
    public DiscountResult calcBestDiscount(Cart cart) {
        DiscountResult result = new DiscountResult();
        double originalTotal = (cart == null) ? 0.0 : cart.getTotal();
        result.setOriginalTotal(originalTotal);

        // 空车 / 无金额 -> 无折扣, 直接走原价
        if (cart == null || cart.getCartItems() == null || cart.getCartItems().isEmpty()
                || originalTotal <= 0) {
            result.setDiscount(0.0);
            result.setFinalTotal(originalTotal);
            return result;
        }

        List<DiscountRule> rules = adminDiscountService.findAllDiscountRule();
        String today = new SimpleDateFormat("yyyy-MM-dd").format(new Date());

        double bestAmount = 0.0;
        DiscountRule bestRule = null;

        if (rules != null) {
            for (DiscountRule rule : rules) {
                // 1) 必须启用, 且在有效期内(起止为空表示不限)
                if (rule.getDstate() != 1) {
                    continue;
                }
                if (rule.getStartTime() != null && !"".equals(rule.getStartTime())
                        && today.compareTo(rule.getStartTime()) < 0) {
                    continue;
                }
                if (rule.getEndTime() != null && !"".equals(rule.getEndTime())
                        && today.compareTo(rule.getEndTime()) > 0) {
                    continue;
                }

                // 2) 计算基数: 全场=整车总价; 分类=购物车里该分类商品的小计之和
                double base = calcBase(cart, rule.getCid(), originalTotal);

                // 3) 门槛/起用金额: 基数必须 >= threshold
                if (base <= 0 || base < rule.getThreshold()) {
                    continue;
                }

                // 4) 折扣金额: 满减=min(减额, 基数); 打折=基数*(1-折扣率)
                double amount;
                if (rule.getDtype() == 1) {            // 满减
                    amount = Math.min(rule.getDvalue(), base);
                } else if (rule.getDtype() == 2) {     // 打折
                    double rate = rule.getDvalue();
                    if (rate <= 0 || rate >= 1) {      // 非法折扣率, 跳过
                        continue;
                    }
                    amount = base * (1 - rate);
                } else {
                    continue;
                }

                // 5) 取折扣最大的一条(不叠加)
                if (amount > bestAmount) {
                    bestAmount = amount;
                    bestRule = rule;
                }
            }
        }

        double discount = round2(bestAmount);
        double finalTotal = round2(originalTotal - discount);
        result.setDiscount(discount);
        result.setFinalTotal(finalTotal);
        if (bestRule != null) {
            result.setRule(bestRule);
            result.setDiscountName(bestRule.getDname());
        }
        return result;
    }

    /** 全场(cid 空) -> 整车总价; 否则 -> 该分类商品的小计之和 */
    private double calcBase(Cart cart, String cid, double originalTotal) {
        if (cid == null || "".equals(cid.trim())) {
            return originalTotal;
        }
        double base = 0.0;
        Map<String, CartItem> items = cart.getCartItems();
        for (CartItem item : items.values()) {
            if (item.getProductVo() != null
                    && cid.equals(item.getProductVo().getCid())) {
                base += item.getSubTotal();
            }
        }
        return base;
    }

    private double round2(double v) {
        return Math.round(v * 100) / 100.0;
    }
}
