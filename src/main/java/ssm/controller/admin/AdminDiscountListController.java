package ssm.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import ssm.entity.DiscountRule;
import ssm.service.AdminDiscountService;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Controller
public class AdminDiscountListController {

    @Autowired
    AdminDiscountService service;

    @RequestMapping(value = "/adminDiscountList", method = RequestMethod.GET)
    public String doGet(HttpServletRequest request) {
        List<DiscountRule> discountList = service.findAllDiscountRule();
        request.setAttribute("discountList", discountList);
        return "/admin/discount/list";
    }
}
