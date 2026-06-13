package ssm.service;

import ssm.entity.Category;
import ssm.entity.Order;
import ssm.entity.OrderItem;
import ssm.entity.Product;
import ssm.vo.ConditionVo;

import java.util.List;

public interface AdminProductService {
    public List<Product> findAllProduct();
    
    public List<Category> findAllCategory();

    public void addProduct(Product product);

    public void delProductById(String pid);

    public Product findProductById(String pid);

    public void updateProduct(Product product);

    public List<Product> findProductListByConditionVo(ConditionVo conditionVo);

    List<Order> findAllOrders(Integer state);

    List<OrderItem> finOrderInfoByOid(String oid);

    void updateOrderState(String oid, int targetState);

    int bulkUpdateOrderState(java.util.List<String> oids, int expectedCurrent, int targetState);
}
