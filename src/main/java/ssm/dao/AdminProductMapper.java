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

    // ========== 看板统计查询 ==========

    /** 订单总数 */
    int countTotalOrders();

    /** 总营收 */
    Double sumTotalRevenue();

    /** 各状态订单数：state=0 未付款，state=1 已付款 */
    List<Map<String, Object>> countOrdersByState();

    /** 热销商品 Top10（按销量降序） */
    List<Map<String, Object>> findTop10HotProducts();

    /** 最近 10 条订单 */
    List<Order> findRecentOrders();
}
