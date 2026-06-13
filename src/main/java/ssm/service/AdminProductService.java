package ssm.service;

import ssm.entity.Category;
import ssm.entity.Order;
import ssm.entity.OrderItem;
import ssm.entity.Product;
import ssm.entity.ProductImage;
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

    List<Order> findAllOrders();

    List<OrderItem> finOrderInfoByOid(String oid);

    /**
     * 根据商品ID查询所有图片
     */
    List<ProductImage> findImagesByPid(String pid);

    /**
     * 保存商品图片列表（先删后增）
     */
    void saveProductImages(String pid, List<ProductImage> images);

    /**
     * 删除商品所有图片记录
     */
    void deleteImagesByPid(String pid);

    /**
     * 删除单张图片
     */
    void deleteImageById(int id);

    /**
     * 更新单张图片（排序/主图标记）
     */
    void updateImage(ProductImage image);
}
