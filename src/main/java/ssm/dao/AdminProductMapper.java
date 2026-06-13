package ssm.dao;

import org.apache.ibatis.annotations.Param;
import ssm.entity.Category;
import ssm.entity.Order;
import ssm.entity.OrderItem;
import ssm.entity.Product;
import ssm.vo.ConditionVo;

import java.util.List;

public interface AdminProductMapper {
    public List<Product> findAllProduct();

    public List<Category> findAllCategory();

    public void addProduct(Product product);

    public void delProductById(String pid);

    public Product findProductById(String pid);

    public void updateProduct(Product product);

    public List<Product> findProductListByConditionVo(ConditionVo conditionVo);

    List<Order> findAllOrders(@Param("state") Integer state);

    List<OrderItem> finOrderInfoByOid(String oid);

    Order findOrderByOid(@Param("oid") String oid);

    int updateOrderState(@Param("oid") String oid, @Param("state") int state);

    int bulkUpdateOrderState(@Param("oids") List<String> oids,
                             @Param("state") int state,
                             @Param("expectedCurrent") int expectedCurrent);
}
