package ssm.controller.admin;

import com.google.gson.Gson;
import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import ssm.entity.Product;
import ssm.entity.ProductImage;
import ssm.service.AdminProductService;
import ssm.utils.CommonsUtils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

@Controller
public class AdminAddProductController {
    @Autowired
    AdminProductService service;

    //添加商品
    @RequestMapping(value = "/adminAddProduct", method = RequestMethod.POST)
    public String addProduct(HttpServletRequest request) throws UnsupportedEncodingException {
        Product product = new Product();
        Map<String, Object> map = new HashMap<>();
        // 收集所有上传的文件路径
        List<String> uploadedFilePaths = new ArrayList<>();

        try {
            DiskFileItemFactory factory = new DiskFileItemFactory();
            ServletFileUpload upload = new ServletFileUpload(factory);
            List<FileItem> parseRequest = upload.parseRequest(request);

            for (FileItem fileItem : parseRequest) {
                if (fileItem.isFormField()) {
                    String fieldName = fileItem.getFieldName();
                    String fieldValue = fileItem.getString("UTF-8");
                    map.put(fieldName, fieldValue);
                } else {
                    // 文件上传项，支持多文件
                    String fileName = fileItem.getName();
                    if (fileName != null && !fileName.trim().isEmpty()) {
                        String path = request.getSession().getServletContext().getRealPath("upload");
                        // 确保目录存在
                        File dir = new File(path);
                        if (!dir.exists()) {
                            dir.mkdirs();
                        }
                        // 用UUID避免文件名冲突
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

                        String filePath = "upload/" + savedFileName;
                        uploadedFilePaths.add(filePath);

                        // 第一张图作为pimage（兼容老逻辑）
                        if (uploadedFilePaths.size() == 1) {
                            map.put("pimage", filePath);
                        }
                    }
                }
            }

            BeanUtils.populate(product, map);
            product.setPid(CommonsUtils.getUUID());
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
            String pDate = format.format(new Date());
            product.setPdate(pDate);
            product.setPflag(0);

            // 如果没有上传图片，给一个默认图片
            if (uploadedFilePaths.isEmpty()) {
                product.setPimage("products/1/c_0033.jpg");
            }

            service.addProduct(product);

            // 将上传的图片保存到product_image表
            if (!uploadedFilePaths.isEmpty()) {
                List<ProductImage> images = new ArrayList<>();
                for (int i = 0; i < uploadedFilePaths.size(); i++) {
                    ProductImage img = new ProductImage();
                    img.setPid(product.getPid());
                    img.setImage_path(uploadedFilePaths.get(i));
                    img.setSort_order(i);
                    img.setIs_primary(i == 0 ? 1 : 0);
                    images.add(img);
                }
                service.saveProductImages(product.getPid(), images);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/adminProductList";
    }
}
