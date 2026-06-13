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
    AdminDiscountService service;

    @RequestMapping(value = "/adminDelDiscount", method = RequestMethod.GET)
    public String delDiscount(HttpServletRequest request) {
        String did = request.getParameter("did");
        service.delDiscountRuleById(did);
        return "redirect:/adminDiscountList";
    }
}
