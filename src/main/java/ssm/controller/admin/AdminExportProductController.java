package ssm.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import ssm.entity.Product;
import ssm.service.AdminProductService;
import ssm.utils.ExportUtil;
import ssm.vo.ConditionVo;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 商品导出控制器
 * 接收与 AdminSearchProductListController 相同的筛选条件（ConditionVo），
 * 将查询结果导出为 Excel 文件。
 */
@Controller
public class AdminExportProductController {

    @Autowired
    private AdminProductService service;

    @RequestMapping(value = "/adminExportProduct", method = RequestMethod.GET)
    public void exportProduct(ConditionVo conditionVo, HttpServletResponse response) throws IOException {
        // 复用搜索查询逻辑，按条件查询商品
        List<Product> productList = service.findProductListByConditionVo(conditionVo);

        String fileName = "商品列表";
        ExportUtil.exportProducts(response, productList, fileName);
    }
}
