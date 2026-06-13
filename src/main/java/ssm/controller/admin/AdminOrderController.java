package ssm.controller.admin;

import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import ssm.entity.Order;
import ssm.entity.OrderItem;
import ssm.service.AdminProductService;
import ssm.utils.ExportUtil;
import sun.rmi.runtime.Log;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Controller
public class AdminOrderController {
    @Autowired
    AdminProductService service;

    /**
     *获得所有订单
     * @param request
     * @return
     */
    @RequestMapping(value = "/findAllOrders")
    public String findAllOrders(HttpServletRequest request){
        List<Order> orderList = service.findAllOrders();
        request.setAttribute("orderList", orderList);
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

    /**
     * 导出订单列表为 Excel。订单列表页没有筛选表单，导出的就是列表当前展示的全部订单。
     */
    @RequestMapping(value = "/adminExportOrderList")
    public void exportOrderList(HttpServletResponse response) throws IOException {
        List<Order> orderList = service.findAllOrders();

        String fileName = "订单列表_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + ".xlsx";
        String[] headers = {"订单编号", "下单时间", "订单金额", "订单状态", "收货人", "联系电话", "收货地址"};

        ExportUtil.export(response, fileName, "订单列表", headers, orderList,
                new ExportUtil.RowMapper<Order>() {
                    @Override
                    public Object[] toRow(Order o) {
                        return new Object[]{
                                o.getOid(),
                                o.getOrderTime(),
                                o.getTotal(),
                                o.getState() == 0 ? "未付款" : "已付款",
                                o.getName(),
                                o.getTelephone(),
                                o.getAddress()
                        };
                    }
                });
    }
}
