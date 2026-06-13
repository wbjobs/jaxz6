package ssm.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import ssm.entity.Category;
import ssm.service.AdminProductService;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Controller
public class AdminAddDiscountUIController {

    @Autowired
    AdminProductService productService;

    @RequestMapping(value = "/adminAddDiscountUI", method = RequestMethod.GET)
    public String showAddForm(HttpServletRequest request) {
        List<Category> categoryList = productService.findAllCategory();
        request.setAttribute("categoryList", categoryList);
        return "/admin/discount/add";
    }
}
