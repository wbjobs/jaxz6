package ssm.controller.admin;

import org.apache.commons.beanutils.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import ssm.entity.Category;
import ssm.entity.Product;
import ssm.service.AdminProductService;
import ssm.utils.ExportUtil;
import ssm.vo.ConditionVo;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Controller
public class AdminSearchProductListController {

    @Autowired
    AdminProductService service;

    @RequestMapping(value = "/adminSearchProductList", method = RequestMethod.POST)
    public String getSearchProductList(HttpServletRequest request) throws UnsupportedEncodingException {
        request.setCharacterEncoding("UTF-8");

        //1、收集表单数据
        Map<String, String[]> properties = request.getParameterMap();
        //2、将散装的查询数据封装到一个VO实体中
        ConditionVo conditionVo = new ConditionVo();
        try {
            BeanUtils.populate(conditionVo, properties);
        } catch (IllegalAccessException | InvocationTargetException e) {
            e.printStackTrace();
        }

        //准备商品类别
        //获得所有的商品的类别数据
        List<Category> categoryList = service.findAllCategory();
        
        //3、将实体类传递到service层
        List<Product> productList = service.findProductListByConditionVo(conditionVo);
        request.setAttribute("condition", conditionVo);
        request.setAttribute("categoryList", categoryList);
        request.setAttribute("productList", productList);
        return "/admin/product/list";
    }

    @RequestMapping(value = "/adminExportProductList", method = RequestMethod.POST)
    public void exportProductList(HttpServletRequest request, HttpServletResponse response) throws IOException {
        request.setCharacterEncoding("UTF-8");

        // 复用与列表查询完全一致的筛选逻辑：把表单参数封装进 ConditionVo
        ConditionVo conditionVo = new ConditionVo();
        try {
            BeanUtils.populate(conditionVo, request.getParameterMap());
        } catch (IllegalAccessException | InvocationTargetException e) {
            e.printStackTrace();
        }

        // 按当前筛选条件查询（不是全表）
        List<Product> productList = service.findProductListByConditionVo(conditionVo);

        String fileName = "商品列表_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + ".xlsx";
        String[] headers = {"商品编号", "商品名称", "市场价", "商城价", "上架日期", "是否热门", "商品描述", "类别ID"};

        ExportUtil.export(response, fileName, "商品列表", headers, productList,
                new ExportUtil.RowMapper<Product>() {
                    @Override
                    public Object[] toRow(Product p) {
                        return new Object[]{
                                p.getPid(),
                                p.getPname(),
                                p.getMarket_price(),
                                p.getShop_price(),
                                p.getPdate(),
                                p.getIs_hot() == 1 ? "是" : "否",
                                p.getPdesc(),
                                p.getCid()
                        };
                    }
                });
    }
}
