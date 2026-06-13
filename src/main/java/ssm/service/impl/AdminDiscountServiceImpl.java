package ssm.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ssm.dao.AdminDiscountMapper;
import ssm.entity.Category;
import ssm.entity.DiscountRule;
import ssm.service.AdminDiscountService;

import java.util.List;

@Service
public class AdminDiscountServiceImpl implements AdminDiscountService {
    @Autowired
    AdminDiscountMapper mapper;

    @Override
    public List<DiscountRule> findAllDiscountRule() {
        return mapper.findAllDiscountRule();
    }

    @Override
    public void addDiscountRule(DiscountRule rule) {
        mapper.addDiscountRule(rule);
    }

    @Override
    public void delDiscountRuleById(String did) {
        mapper.delDiscountRuleById(did);
    }

    @Override
    public DiscountRule findDiscountRuleById(String did) {
        return mapper.findDiscountRuleById(did);
    }

    @Override
    public void updateDiscountRule(DiscountRule rule) {
        mapper.updateDiscountRule(rule);
    }

    @Override
    public List<Category> findAllCategory() {
        return mapper.findAllCategory();
    }
}
