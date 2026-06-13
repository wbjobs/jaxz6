package ssm.dao;

import ssm.entity.Category;
import ssm.entity.DiscountRule;

import java.util.List;

public interface AdminDiscountMapper {
    List<DiscountRule> findAllDiscountRule();

    void addDiscountRule(DiscountRule rule);

    void delDiscountRuleById(String did);

    DiscountRule findDiscountRuleById(String did);

    void updateDiscountRule(DiscountRule rule);

    List<Category> findAllCategory();
}
