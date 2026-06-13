package ssm.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import ssm.entity.Order;
import ssm.service.AdminProductService;
import ssm.utils.ExportUtil;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 订单导出控制器
 * 将所有订单数据导出为 Excel 文件。
 */
@Controller
public class AdminExportOrderController {

    @Autowired
    private AdminProductService service;

    @RequestMapping(value = "/adminExportOrder", method = RequestMethod.GET)
    public void exportOrder(HttpServletResponse response) throws IOException {
        List<Order> orderList = service.findAllOrders();

        String fileName = "订单列表";
        ExportUtil.exportOrders(response, orderList, fileName);
    }
}
