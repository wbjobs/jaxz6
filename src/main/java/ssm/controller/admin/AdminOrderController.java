package ssm.controller.admin;

import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import ssm.entity.Order;
import ssm.entity.OrderItem;
import ssm.entity.OrderStatus;
import ssm.service.AdminProductService;
import ssm.service.OrderService;
import ssm.vo.TransitionResult;
import sun.rmi.runtime.Log;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;

@Controller
public class AdminOrderController {
    @Autowired
    AdminProductService service;

    @Autowired
    OrderService orderService;

    /**
     *获得所有订单（支持按状态筛选）
     * @param request
     * @return
     */
    @RequestMapping(value = "/findAllOrders")
    public String findAllOrders(HttpServletRequest request,
                                @RequestParam(value = "state", required = false) Integer state){
        List<Order> orderList = orderService.findOrdersByState(state);
        request.setAttribute("orderList", orderList);
        request.setAttribute("selectedState", state);
        request.setAttribute("statusList", OrderStatus.values());
        return "admin/order/list";
    }

    //根据订单id查询订单项和商品信息
    @ResponseBody
    @RequestMapping(value = "/findOrderInfoByOid",
        produces = {"text/html;charset=UTF-8"})
    public String findOrderInfoByOid(HttpServletRequest request){
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        String oid = request.getParameter("oid");
        List<OrderItem> orderItemList = service.finOrderInfoByOid(oid);
        Gson gson = new Gson();
        System.out.println(gson.toJson(orderItemList));
        return gson.toJson(orderItemList);
    }

    //批量/单条修改订单状态（带流转校验）
    @ResponseBody
    @RequestMapping(value = "/admin/changeOrderState",
        produces = {"text/html;charset=UTF-8"})
    public String changeOrderState(@RequestParam("action") String action,
                                   @RequestParam("oids") String oids){
        List<String> oidList = new ArrayList<>();
        if (oids != null) {
            for (String o : oids.split(",")) {
                String t = o.trim();
                if (!t.isEmpty()) {
                    oidList.add(t);
                }
            }
        }
        TransitionResult result = orderService.changeState(action, oidList);
        return new Gson().toJson(result);
    }
}
