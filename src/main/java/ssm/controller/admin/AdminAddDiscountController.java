package ssm.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import ssm.entity.DiscountRule;
import ssm.service.AdminDiscountService;
import ssm.utils.CommonsUtils;

import javax.servlet.http.HttpServletRequest;
import java.text.SimpleDateFormat;

@Controller
public class AdminAddDiscountController {

    @Autowired
    AdminDiscountService discountService;

    @RequestMapping(value = "/adminAddDiscount", method = RequestMethod.POST)
    public String add(HttpServletRequest request) throws Exception {
        request.setCharacterEncoding("UTF-8");

        DiscountRule rule = new DiscountRule();
        rule.setRule_id(CommonsUtils.getUUID());
        rule.setName(request.getParameter("name"));
        rule.setType(Integer.parseInt(request.getParameter("type")));
        rule.setDiscount_value(Double.parseDouble(request.getParameter("discount_value")));
        rule.setMin_purchase(Double.parseDouble(request.getParameter("min_purchase")));

        String categoryId = request.getParameter("category_id");
        if (categoryId != null && !categoryId.isEmpty()) {
            rule.setCategory_id(categoryId);
        } else {
            rule.setCategory_id(null);
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        rule.setStart_date(sdf.parse(request.getParameter("start_date")));
        rule.setEnd_date(sdf.parse(request.getParameter("end_date")));
        rule.setEnabled(Integer.parseInt(request.getParameter("enabled")));

        discountService.addDiscountRule(rule);
        return "redirect:/adminDiscountList";
    }
}
