package ssm.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import ssm.entity.Category;
import ssm.entity.DiscountRule;
import ssm.service.AdminDiscountService;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Controller
public class AdminUpdateDiscountUIController {

    @Autowired
    AdminDiscountService service;

    @RequestMapping(value = "/adminUpdateDiscountUI", method = RequestMethod.GET)
    public String updateDiscountUI(HttpServletRequest request) {
        String did = request.getParameter("did");
        DiscountRule rule = service.findDiscountRuleById(did);
        request.setAttribute("rule", rule);

        List<Category> categoryList = service.findAllCategory();
        request.setAttribute("categoryList", categoryList);
        return "/admin/discount/edit";
    }
}
