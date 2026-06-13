package ssm.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ssm.dao.ProductImageMapper;
import ssm.entity.ProductImage;
import ssm.service.ProductImageService;
import ssm.utils.CommonsUtils;

import java.util.List;

@Service
public class ProductImageServiceImpl implements ProductImageService {

    @Autowired
    ProductImageMapper mapper;

    @Override
    public List<ProductImage> listImages(String pid) {
        return mapper.findImagesByPid(pid);
    }

    @Override
    @Transactional
    public ProductImage addImage(String pid, String imagePath) {
        ProductImage img = new ProductImage();
        img.setId(CommonsUtils.getUUID());
        img.setPid(pid);
        img.setImagePath(imagePath);

        if (mapper.countByPid(pid) == 0) {
            // 第一张图：作为主图
            img.setSortNo(0);
            img.setIsMain(1);
        } else {
            img.setSortNo(mapper.findMaxSortNo(pid) + 1);
            img.setIsMain(0);
        }
        mapper.addImage(img);

        // 主图镜像到 product.pimage（兼容旧单图逻辑）
        if (img.getIsMain() == 1) {
            mapper.updateProductMainImage(pid, imagePath);
        }
        return img;
    }

    @Override
    @Transactional
    public void deleteImage(String id) {
        ProductImage img = mapper.findImageById(id);
        if (img == null) {
            return;
        }
        mapper.deleteImageById(id);

        // 删的是主图：把剩余图片中 sort_no 最小的顺位为新主图并镜像
        if (img.getIsMain() == 1) {
            ProductImage next = mapper.findFirstByPid(img.getPid());
            if (next != null) {
                mapper.setMainById(next.getId());
                mapper.updateProductMainImage(img.getPid(), next.getImagePath());
            }
            // 若已无图片，保留 product.pimage 原值，避免旧页面显示破图
        }
    }

    @Override
    @Transactional
    public void setMain(String id) {
        ProductImage img = mapper.findImageById(id);
        if (img == null) {
            return;
        }
        mapper.clearMainByPid(img.getPid());
        mapper.setMainById(id);
        mapper.updateProductMainImage(img.getPid(), img.getImagePath());
    }

    @Override
    @Transactional
    public void reorder(String pid, List<String> orderedIds) {
        if (orderedIds == null) {
            return;
        }
        for (int i = 0; i < orderedIds.size(); i++) {
            mapper.updateSortNo(orderedIds.get(i), i);
        }
    }
}
