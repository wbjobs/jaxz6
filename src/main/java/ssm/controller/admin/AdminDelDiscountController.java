package ssm.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import ssm.service.AdminDiscountService;

import javax.servlet.http.HttpServletRequest;

@Controller
public class AdminDelDiscountController {

    @Autowired
    AdminDiscountService discountService;

    @RequestMapping(value = "/adminDelDiscount", method = RequestMethod.GET)
    public String delete(HttpServletRequest request) {
        String ruleId = request.getParameter("ruleId");
        discountService.delDiscountRuleById(ruleId);
        return "redirect:/adminDiscountList";
    }
}
