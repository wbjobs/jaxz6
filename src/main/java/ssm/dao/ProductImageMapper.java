package ssm.dao;

import org.apache.ibatis.annotations.Param;
import ssm.entity.ProductImage;

import java.util.List;

public interface ProductImageMapper {

    /**
     * 根据商品ID查询所有图片，按sort_order排序
     */
    List<ProductImage> findImagesByPid(@Param("pid") String pid);

    /**
     * 插入单张图片
     */
    void addImage(ProductImage image);

    /**
     * 删除某商品的所有图片记录
     */
    void deleteImagesByPid(@Param("pid") String pid);

    /**
     * 删除单张图片
     */
    void deleteImageById(@Param("id") int id);

    /**
     * 更新单张图片的排序和主图标记
     */
    void updateImage(ProductImage image);
}
