package ssm.dao;

import ssm.entity.Category;
import ssm.entity.Order;
import ssm.entity.OrderItem;
import ssm.entity.Product;
import ssm.vo.ConditionVo;

import java.util.List;
import java.util.Map;

public interface AdminProductMapper {
    public List<Product> findAllProduct();

    public List<Category> findAllCategory();

    public void addProduct(Product product);

    public void delProductById(String pid);

    public Product findProductById(String pid);

    public void updateProduct(Product product);

    public List<Product> findProductListByConditionVo(ConditionVo conditionVo);

    List<Order> findAllOrders();

    List<OrderItem> finOrderInfoByOid(String oid);

    // ===== 后台数据看板聚合查询 =====
    // 总订单数（全部状态）
    Long countAllOrders();

    // 总营收（仅已付款 state=1）
    Double sumPaidRevenue();

    // 各状态订单数（全部状态，仅返回存在的状态）
    List<Map<String, Object>> countOrdersByStatus();

    // 热销商品 Top10（仅已付款订单中的销量）
    List<Map<String, Object>> findHotProducts();

    // 最近订单 10 条（全部状态）
    List<Order> findRecentOrders();
}
