package ssm.service;

import ssm.entity.DiscountRule;

import java.util.List;

public interface AdminDiscountService {
    List<DiscountRule> findAllDiscountRules();

    DiscountRule findDiscountRuleById(String ruleId);

    void addDiscountRule(DiscountRule rule);

    void updateDiscountRule(DiscountRule rule);

    void delDiscountRuleById(String ruleId);
}
