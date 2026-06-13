package ssm.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import ssm.service.AdminProductService;

import javax.servlet.http.HttpServletRequest;

@Controller
public class AdminDelProductController {

    @Autowired
    AdminProductService service;

    @RequestMapping(value = "/adminDelProduct", method = RequestMethod.GET)
    public String delProduct(HttpServletRequest request){
        String pid = request.getParameter("pid");
        // 先删除图片记录（数据库外键CASCADE也会处理，但代码层显式删除更安全）
        service.deleteImagesByPid(pid);
        service.delProductById(pid);
        return "redirect:/adminProductList";
    }
}
