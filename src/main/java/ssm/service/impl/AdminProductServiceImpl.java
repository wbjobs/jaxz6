package ssm.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ssm.cache.RedisCache;
import ssm.dao.AdminProductMapper;
import ssm.entity.Category;
import ssm.entity.Order;
import ssm.entity.OrderItem;
import ssm.entity.Product;
import ssm.service.AdminProductService;
import ssm.vo.ConditionVo;

import java.util.List;

@Service
public class AdminProductServiceImpl implements AdminProductService {
    @Autowired
    AdminProductMapper mapper;
    @Autowired
    RedisCache redisCache;

    @Override
    public List<Product> findAllProduct() {
        return mapper.findAllProduct();
    }

    @Override
    public List<Category> findAllCategory() {
        return mapper.findAllCategory();
    }

    @Override
    public void addProduct(Product product) {
        mapper.addProduct(product);
        //商品新增后，清除首页热门/最新商品缓存
        clearProductListCache();
    }

    @Override
    public void delProductById(String pid) {
        mapper.delProductById(pid);
        //商品删除后，清除首页热门/最新商品缓存
        clearProductListCache();
    }

    @Override
    public Product findProductById(String pid) {
        return mapper.findProductById(pid);
    }

    @Override
    public void updateProduct(Product product) {
        mapper.updateProduct(product);
        //商品修改后，清除首页热门/最新商品缓存
        clearProductListCache();
    }

    @Override
    public List<Product> findProductListByConditionVo(ConditionVo conditionVo) {
        return mapper.findProductListByConditionVo(conditionVo);
    }

    @Override
    public List<Order> findAllOrders() {
        return mapper.findAllOrders();
    }

    @Override
    public List<OrderItem> finOrderInfoByOid(String oid) {
        return mapper.finOrderInfoByOid(oid);
    }

    /**
     * 商品数据变更后清除首页相关缓存，避免用户看到旧数据。
     * 商品的增删改会影响首页的热门商品与最新商品列表，所以一并清除。
     */
    private void clearProductListCache(){
        redisCache.delete(RedisCache.KEY_HOT_PRODUCT_LIST);
        redisCache.delete(RedisCache.KEY_NEW_PRODUCT_LIST);
    }
}
