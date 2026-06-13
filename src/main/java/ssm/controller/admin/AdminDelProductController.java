package ssm.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import ssm.cache.RedisCache;
import ssm.service.AdminProductService;

import javax.servlet.http.HttpServletRequest;

@Controller
public class AdminDelProductController {

    @Autowired
    AdminProductService service;
    @Autowired
    private RedisCache cache;
    
    @RequestMapping(value = "/adminDelProduct", method = RequestMethod.GET)
    public String delProduct(HttpServletRequest request){
        String pid = request.getParameter("pid");
        service.delProductById(pid);
        // 清除热门商品和最新商品缓存
        cache.delete("hotProductListJson");
        cache.delete("newProductListJson");
        return "redirect:/adminProductList";
    }
}
