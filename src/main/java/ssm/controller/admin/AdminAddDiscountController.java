package ssm.controller.admin;

import org.apache.commons.beanutils.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import ssm.entity.DiscountRule;
import ssm.service.AdminDiscountService;
import ssm.utils.CommonsUtils;

import javax.servlet.http.HttpServletRequest;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

@Controller
public class AdminAddDiscountController {

    @Autowired
    AdminDiscountService service;

    @RequestMapping(value = "/adminAddDiscount", method = RequestMethod.POST)
    public String addDiscount(HttpServletRequest request) throws UnsupportedEncodingException {
        request.setCharacterEncoding("UTF-8");
        //1、获取表单数据
        Map<String, String[]> properties = request.getParameterMap();
        //2、封装到 DiscountRule
        DiscountRule rule = new DiscountRule();
        try {
            BeanUtils.populate(rule, properties);
        } catch (IllegalAccessException | InvocationTargetException e) {
            e.printStackTrace();
        }
        //3、补充表单中没有的字段: 主键
        rule.setDid(CommonsUtils.getUUID());
        //4、传递给 service 层
        service.addDiscountRule(rule);
        return "redirect:/adminDiscountList";
    }
}
