package ssm.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import ssm.entity.Order;
import ssm.service.AdminProductService;

import javax.servlet.http.HttpServletRequest;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;

@Controller
public class AdminDashboardController {

    @Autowired
    private AdminProductService service;

    @RequestMapping(value = "/adminDashboard", method = RequestMethod.GET)
    public String dashboard(HttpServletRequest request) {
        int totalOrders = service.countTotalOrders();
        request.setAttribute("totalOrders", totalOrders);

        // 有订单时才加载详细数据
        if (totalOrders > 0) {
            Double totalRevenue = service.sumTotalRevenue();
            request.setAttribute("totalRevenue", totalRevenue != null ? totalRevenue : 0.0);

            // 各状态订单数
            List<Map<String, Object>> stateCounts = service.countOrdersByState();
            long paidCount = 0;
            long unpaidCount = 0;
            for (Map<String, Object> row : stateCounts) {
                Object stateObj = row.get("state");
                Object cntObj = row.get("cnt");
                int state = stateObj != null ? Integer.parseInt(stateObj.toString()) : -1;
                long cnt = cntObj != null ? Long.parseLong(cntObj.toString()) : 0;
                if (state == 1) {
                    paidCount = cnt;
                } else if (state == 0) {
                    unpaidCount = cnt;
                }
            }
            request.setAttribute("paidCount", paidCount);
            request.setAttribute("unpaidCount", unpaidCount);

            // 热销 Top10
            List<Map<String, Object>> topProducts = service.findTop10HotProducts();
            request.setAttribute("topProducts", topProducts);

            // 最近订单
            List<Order> recentOrders = service.findRecentOrders();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            request.setAttribute("recentOrders", recentOrders);
            request.setAttribute("dateFmt", sdf);
        }

        request.setAttribute("hasOrders", totalOrders > 0);
        return "/admin/welcome";
    }
}
