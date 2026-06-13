package ssm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import ssm.entity.DiscountRule;
import ssm.dao.DiscountRuleMapper;
import ssm.utils.DiscountResult;
import ssm.utils.DiscountUtils;
import ssm.vo.Cart;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
public class DiscountPreviewController {

    @Autowired
    DiscountRuleMapper discountRuleMapper;

    @ResponseBody
    @RequestMapping(value = "/previewDiscount", produces = "application/json;charset=UTF-8")
    public String preview(HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null || cart.getCartItems().isEmpty()) {
            return "{\"originalTotal\":0,\"discountAmount\":0,\"finalTotal\":0}";
        }
        double original = cart.getTotal();
        double discount = 0.0;

        List<DiscountRule> rules = discountRuleMapper.findActiveDiscountRules();
        if (rules != null && !rules.isEmpty()) {
            DiscountResult result = DiscountUtils.calculateBestDiscount(cart, rules);
            if (result != null) {
                discount = result.getDiscountAmount();
            }
        }

        double finalTotal = original - discount;
        if (finalTotal < 0) finalTotal = 0;

        return String.format("{\"originalTotal\":%.2f,\"discountAmount\":%.2f,\"finalTotal\":%.2f}",
                original, discount, finalTotal);
    }
}
