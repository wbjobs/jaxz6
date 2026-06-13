package ssm.dao;

import ssm.entity.DiscountRule;

import java.util.List;

public interface DiscountRuleMapper {
    List<DiscountRule> findAllDiscountRules();

    DiscountRule findDiscountRuleById(String rule_id);

    void addDiscountRule(DiscountRule rule);

    void updateDiscountRule(DiscountRule rule);

    void delDiscountRuleById(String rule_id);

    List<DiscountRule> findActiveDiscountRules();
}
