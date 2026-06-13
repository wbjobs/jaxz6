package ssm.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import ssm.entity.Category;
import ssm.service.AdminDiscountService;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Controller
public class AdminAddDiscountUIController {

    @Autowired
    AdminDiscountService service;

    @RequestMapping(value = "/adminAddDiscountUI", method = RequestMethod.GET)
    public String addDiscountUI(HttpServletRequest request) {
        List<Category> categoryList = service.findAllCategory();
        request.setAttribute("categoryList", categoryList);
        return "/admin/discount/add";
    }
}
