package ssm.service;

import ssm.entity.ProductImage;

import java.util.List;

public interface ProductImageService {

    // 某商品的图片列表（主图在前，其余按 sort_no 升序）
    List<ProductImage> listImages(String pid);

    // 新增一张图片。若是该商品第一张图，则自动设为主图并镜像到 product.pimage。
    ProductImage addImage(String pid, String imagePath);

    // 删除一张图片。若删除的是主图，自动把顺位第一张设为新主图并镜像。
    void deleteImage(String id);

    // 设为主图（清掉同商品其它主图标记），并镜像到 product.pimage。
    void setMain(String id);

    // 按给定 id 顺序重排 sort_no。
    void reorder(String pid, List<String> orderedIds);
}
