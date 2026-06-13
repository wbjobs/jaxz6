package ssm.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import ssm.entity.Category;
import ssm.entity.DiscountRule;
import ssm.service.AdminDiscountService;
import ssm.service.AdminProductService;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Controller
public class AdminDiscountListController {

    @Autowired
    AdminDiscountService discountService;

    @Autowired
    AdminProductService productService;

    @RequestMapping(value = "/adminDiscountList", method = RequestMethod.GET)
    public String list(HttpServletRequest request) {
        List<DiscountRule> ruleList = discountService.findAllDiscountRules();
        List<Category> categoryList = productService.findAllCategory();
        request.setAttribute("ruleList", ruleList);
        request.setAttribute("categoryList", categoryList);
        return "/admin/discount/list";
    }
}
