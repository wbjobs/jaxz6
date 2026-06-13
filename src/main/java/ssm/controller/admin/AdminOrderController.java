package ssm.controller.admin;

import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import ssm.entity.Order;
import ssm.entity.OrderItem;
import ssm.entity.OrderState;
import ssm.exception.OrderStateException;
import ssm.service.AdminProductService;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class AdminOrderController {
    @Autowired
    AdminProductService service;

    /**
     * List all orders, with optional state filter.
     */
    @RequestMapping(value = "/findAllOrders")
    public String findAllOrders(HttpServletRequest request,
                                @RequestParam(value = "state", required = false) Integer state){
        List<Order> orderList = service.findAllOrders(state);
        request.setAttribute("orderList", orderList);
        request.setAttribute("currentState", state);
        request.setAttribute("allStates", OrderState.values());
        return "admin/order/list";
    }

    /**
     * Get order items for a specific order (AJAX JSON).
     */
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

    // ========== Order State Management Endpoints ==========

    /**
     * Mark order as paid (0 -> 1).
     */
    @RequestMapping(value = "/admin/order/pay/{oid}", method = RequestMethod.POST)
    @ResponseBody
    public Map<String, Object> markPaid(@PathVariable String oid) {
        return executeTransition(oid, OrderState.PAID);
    }

    /**
     * Ship order (1 -> 2).
     */
    @RequestMapping(value = "/admin/order/ship/{oid}", method = RequestMethod.POST)
    @ResponseBody
    public Map<String, Object> ship(@PathVariable String oid) {
        return executeTransition(oid, OrderState.SHIPPED);
    }

    /**
     * Refund order (1 -> 6).
     */
    @RequestMapping(value = "/admin/order/refund/{oid}", method = RequestMethod.POST)
    @ResponseBody
    public Map<String, Object> refund(@PathVariable String oid) {
        return executeTransition(oid, OrderState.REFUNDED);
    }

    /**
     * Reset refunded order back to pending (6 -> 0).
     */
    @RequestMapping(value = "/admin/order/reset/{oid}", method = RequestMethod.POST)
    @ResponseBody
    public Map<String, Object> resetToPending(@PathVariable String oid) {
        return executeTransition(oid, OrderState.PENDING);
    }

    /**
     * Bulk action on selected orders.
     */
    @RequestMapping(value = "/admin/order/bulk", method = RequestMethod.POST)
    @ResponseBody
    public Map<String, Object> bulkAction(@RequestParam("oids") List<String> oids,
                                           @RequestParam("action") String action,
                                           @RequestParam("expectedState") int expectedState) {
        Map<String, Object> result = new HashMap<>();
        try {
            OrderState target;
            switch (action) {
                case "ship":
                    target = OrderState.SHIPPED;
                    break;
                case "refund":
                    target = OrderState.REFUNDED;
                    break;
                default:
                    result.put("success", false);
                    result.put("message", "\u4e0d\u652f\u6301\u7684\u6279\u91cf\u64cd\u4f5c: " + action);
                    return result;
            }
            int count = service.bulkUpdateOrderState(oids, expectedState, target.getCode());
            result.put("success", true);
            result.put("message", "\u6210\u529f\u66f4\u65b0 " + count + " \u4e2a\u8ba2\u5355");
        } catch (OrderStateException e) {
            result.put("success", false);
            result.put("message", e.getMessage());
        }
        return result;
    }

    /**
     * Helper: execute a single order state transition.
     */
    private Map<String, Object> executeTransition(String oid, OrderState target) {
        Map<String, Object> result = new HashMap<>();
        try {
            service.updateOrderState(oid, target.getCode());
            result.put("success", true);
            result.put("message", "\u64cd\u4f5c\u6210\u529f");
        } catch (OrderStateException e) {
            result.put("success", false);
            result.put("message", e.getMessage());
        }
        return result;
    }
}
