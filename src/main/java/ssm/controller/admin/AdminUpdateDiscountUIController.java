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
public class AdminUpdateDiscountUIController {

    @Autowired
    AdminDiscountService discountService;

    @Autowired
    AdminProductService productService;

    @RequestMapping(value = "/adminUpdateDiscountUI", method = RequestMethod.GET)
    public String showEditForm(HttpServletRequest request) {
        String ruleId = request.getParameter("ruleId");
        DiscountRule rule = discountService.findDiscountRuleById(ruleId);
        List<Category> categoryList = productService.findAllCategory();
        request.setAttribute("rule", rule);
        request.setAttribute("categoryList", categoryList);
        return "/admin/discount/edit";
    }
}
