package ssm.dao;

import org.apache.ibatis.annotations.Param;
import ssm.entity.ProductImage;

import java.util.List;

public interface ProductImageMapper {

    // 某商品的全部图片，主图在前，其余按 sort_no 升序
    List<ProductImage> findImagesByPid(@Param("pid") String pid);

    ProductImage findImageById(@Param("id") String id);

    // 删除主图后用于顺位：按 sort_no 升序取第一条
    ProductImage findFirstByPid(@Param("pid") String pid);

    int countByPid(@Param("pid") String pid);

    int findMaxSortNo(@Param("pid") String pid);

    void addImage(ProductImage img);

    void deleteImageById(@Param("id") String id);

    // 将某商品所有图片置为非主图
    void clearMainByPid(@Param("pid") String pid);

    // 将某张图片置为主图
    void setMainById(@Param("id") String id);

    void updateSortNo(@Param("id") String id, @Param("sortNo") int sortNo);

    // 主图镜像：把当前主图路径写回 product.pimage（兼容旧单图逻辑）
    void updateProductMainImage(@Param("pid") String pid, @Param("pimage") String pimage);
}
