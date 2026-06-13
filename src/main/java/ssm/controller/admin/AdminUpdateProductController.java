package ssm.controller.admin;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import ssm.entity.Product;
import ssm.entity.ProductImage;
import ssm.service.AdminProductService;
import ssm.utils.CommonsUtils;

import javax.servlet.http.HttpServletRequest;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

@Controller
public class AdminUpdateProductController {

    @Autowired
    AdminProductService service;

    @RequestMapping(value = "/adminUpdateProduct", method = RequestMethod.POST)
    public String doUpdateProduct(HttpServletRequest request) {
        Product product = new Product();
        Map<String, Object> map = new HashMap<>();
        // 收集新上传的文件路径
        List<String> newUploadedFilePaths = new ArrayList<>();

        try {
            DiskFileItemFactory factory = new DiskFileItemFactory();
            ServletFileUpload upload = new ServletFileUpload(factory);
            upload.setHeaderEncoding("UTF-8");
            List<FileItem> parseRequest = upload.parseRequest(request);

            // 收集需要保留的已有图片ID列表
            List<Integer> keepImageIds = new ArrayList<>();

            for (FileItem fileItem : parseRequest) {
                if (fileItem.isFormField()) {
                    String fieldName = fileItem.getFieldName();
                    String fieldValue = fileItem.getString("UTF-8");

                    // 收集保留的图片ID
                    if ("keepImageIds".equals(fieldName)) {
                        if (fieldValue != null && !fieldValue.trim().isEmpty()) {
                            String[] ids = fieldValue.split(",");
                            for (String idStr : ids) {
                                try {
                                    keepImageIds.add(Integer.parseInt(idStr.trim()));
                                } catch (NumberFormatException ignored) {
                                }
                            }
                        }
                    } else {
                        map.put(fieldName, fieldValue);
                    }
                } else {
                    // 文件上传项
                    String fileName = fileItem.getName();
                    if (fileName != null && !fileName.trim().isEmpty()) {
                        String path = request.getSession().getServletContext().getRealPath("upload");
                        File dir = new File(path);
                        if (!dir.exists()) {
                            dir.mkdirs();
                        }
                        String ext = "";
                        int dotIndex = fileName.lastIndexOf(".");
                        if (dotIndex >= 0) {
                            ext = fileName.substring(dotIndex);
                        }
                        String savedFileName = CommonsUtils.getUUID() + ext;

                        InputStream in = fileItem.getInputStream();
                        OutputStream out = new FileOutputStream(path + "/" + savedFileName);
                        IOUtils.copy(in, out);
                        in.close();
                        out.close();
                        fileItem.delete();

                        newUploadedFilePaths.add("upload/" + savedFileName);
                    }
                }
            }

            BeanUtils.populate(product, map);

            // 处理图片：合并已有图片 + 新上传图片
            List<ProductImage> existingImages = service.findImagesByPid(product.getPid());

            // 构建最终的图片列表：保留的旧图 + 新上传的图
            List<ProductImage> allImages = new ArrayList<>();

            // 保留的旧图（按原有sort_order排序）
            for (ProductImage existingImg : existingImages) {
                if (keepImageIds.contains(existingImg.getId())) {
                    allImages.add(existingImg);
                }
            }

            // 新上传的图片
            for (String filePath : newUploadedFilePaths) {
                ProductImage img = new ProductImage();
                img.setPid(product.getPid());
                img.setImage_path(filePath);
                allImages.add(img);
            }

            // 确定主图路径
            String primaryImagePath = null;
            if (!allImages.isEmpty()) {
                primaryImagePath = allImages.get(0).getImage_path();
            }

            // 如果没有图片，使用原来的pimage或默认值
            if (primaryImagePath == null) {
                if (product.getPimage() != null && !product.getPimage().isEmpty()) {
                    primaryImagePath = product.getPimage();
                } else {
                    primaryImagePath = "products/1/c_0033.jpg";
                }
            }
            product.setPimage(primaryImagePath);

            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
            String pDate = format.format(new Date());
            product.setPdate(pDate);
            product.setPflag(0);

            service.updateProduct(product);

            // 保存product_image表
            if (!allImages.isEmpty()) {
                service.saveProductImages(product.getPid(), allImages);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "redirect:/adminProductList";
    }
}
