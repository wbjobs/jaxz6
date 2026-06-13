package ssm.service;

import ssm.vo.Cart;
import ssm.vo.DiscountResult;

public interface DiscountService {
    /**
     * 根据购物车计算最优折扣。
     * 规则: 先算原价(cart.total 原始累加值, 不改动), 再匹配启用且在有效期内的规则,
     * 满减/打折分别计算折扣金额(分类规则只作用于该分类商品小计, 全场规则作用于整车),
     * 取折扣最大的一条(不叠加)。没匹配到任何规则时 discount=0, finalTotal=originalTotal。
     */
    DiscountResult calcBestDiscount(Cart cart);
}
