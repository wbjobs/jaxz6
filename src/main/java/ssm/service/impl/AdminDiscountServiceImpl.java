package ssm.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ssm.dao.DiscountRuleMapper;
import ssm.entity.DiscountRule;
import ssm.service.AdminDiscountService;

import java.util.List;

@Service
public class AdminDiscountServiceImpl implements AdminDiscountService {

    @Autowired
    DiscountRuleMapper mapper;

    @Override
    public List<DiscountRule> findAllDiscountRules() {
        return mapper.findAllDiscountRules();
    }

    @Override
    public DiscountRule findDiscountRuleById(String ruleId) {
        return mapper.findDiscountRuleById(ruleId);
    }

    @Override
    public void addDiscountRule(DiscountRule rule) {
        mapper.addDiscountRule(rule);
    }

    @Override
    public void updateDiscountRule(DiscountRule rule) {
        mapper.updateDiscountRule(rule);
    }

    @Override
    public void delDiscountRuleById(String ruleId) {
        mapper.delDiscountRuleById(ruleId);
    }
}
