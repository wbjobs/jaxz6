package ssm.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ssm.dao.AdminProductMapper;
import ssm.dao.ProductImageMapper;
import ssm.entity.Category;
import ssm.entity.Order;
import ssm.entity.OrderItem;
import ssm.entity.Product;
import ssm.entity.ProductImage;
import ssm.service.AdminProductService;
import ssm.vo.ConditionVo;

import java.util.List;

@Service
public class AdminProductServiceImpl implements AdminProductService {
    @Autowired
    AdminProductMapper mapper;

    @Autowired
    ProductImageMapper productImageMapper;
    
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
    }

    @Override
    public void delProductById(String pid) {
        mapper.delProductById(pid);
    }

    @Override
    public Product findProductById(String pid) {
        return mapper.findProductById(pid);
    }

    @Override
    public void updateProduct(Product product) {
        mapper.updateProduct(product);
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

    @Override
    public List<ProductImage> findImagesByPid(String pid) {
        return productImageMapper.findImagesByPid(pid);
    }

    @Override
    @Transactional
    public void saveProductImages(String pid, List<ProductImage> images) {
        // 先删除该商品的所有图片记录
        productImageMapper.deleteImagesByPid(pid);
        // 再逐张插入
        for (int i = 0; i < images.size(); i++) {
            ProductImage img = images.get(i);
            img.setPid(pid);
            img.setSort_order(i);
            img.setIs_primary(i == 0 ? 1 : 0);
            productImageMapper.addImage(img);
        }
    }

    @Override
    public void deleteImagesByPid(String pid) {
        productImageMapper.deleteImagesByPid(pid);
    }

    @Override
    public void deleteImageById(int id) {
        productImageMapper.deleteImageById(id);
    }

    @Override
    public void updateImage(ProductImage image) {
        productImageMapper.updateImage(image);
    }
}
