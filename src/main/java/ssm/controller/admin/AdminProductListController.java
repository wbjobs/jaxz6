package ssm.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import ssm.entity.Category;
import ssm.entity.Product;
import ssm.service.AdminProductService;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

@Controller
public class AdminProductListController {
    
    @Autowired
    AdminProductService service;
    
    @RequestMapping(value="/admin/home", method = RequestMethod.GET)
    private String getHome(){
        return "/admin/home";
    }

    /**
     * 后台首页数据看板：总订单数、总营收、各状态订单数、热销商品Top10、最近订单
     * 作为 admin/home.jsp 中 mainFrame 的默认内容加载。
     */
    @RequestMapping(value = "/adminDashboard", method = RequestMethod.GET)
    private String adminDashboard(HttpServletRequest request){
        Long orderCount = service.countAllOrders();
        long totalOrders = orderCount == null ? 0L : orderCount;

        request.setAttribute("totalOrders", totalOrders);
        request.setAttribute("totalRevenue", service.sumPaidRevenue());
        request.setAttribute("statusCounts", service.countOrdersByStatus());
        request.setAttribute("hotProducts", service.findHotProducts());
        request.setAttribute("recentOrders", service.findRecentOrders());
        request.setAttribute("hasData", totalOrders > 0);
        return "admin/welcome";
    }

    @RequestMapping(value = "/adminProductList", method = RequestMethod.GET)
    protected String doGet(HttpServletRequest request, HttpServletResponse response){
        List<Product> productList = service.findAllProduct();
        List<Category> categoryList = service.findAllCategory();
        request.setAttribute("categoryList", categoryList);
        request.setAttribute("productList", productList);
        return "/admin/product/list";
    }
}
