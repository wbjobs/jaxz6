package ssm.service;

import ssm.entity.Category;
import ssm.entity.Order;
import ssm.entity.OrderItem;
import ssm.entity.Product;
import ssm.vo.ConditionVo;

import java.util.List;
import java.util.Map;

public interface AdminProductService {
    public List<Product> findAllProduct();

    public List<Category> findAllCategory();

    public void addProduct(Product product);

    public void delProductById(String pid);

    public Product findProductById(String pid);

    public void updateProduct(Product product);

    public List<Product> findProductListByConditionVo(ConditionVo conditionVo);

    List<Order> findAllOrders();

    List<OrderItem> finOrderInfoByOid(String oid);

    // ========== 看板统计 ==========

    int countTotalOrders();

    Double sumTotalRevenue();

    List<Map<String, Object>> countOrdersByState();

    List<Map<String, Object>> findTop10HotProducts();

    List<Order> findRecentOrders();
}
