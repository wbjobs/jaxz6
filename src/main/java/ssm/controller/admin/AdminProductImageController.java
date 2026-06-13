package ssm.controller.admin;

import com.google.gson.Gson;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import ssm.entity.ProductImage;
import ssm.service.ProductImageService;
import ssm.utils.CommonsUtils;

import javax.servlet.http.HttpServletRequest;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 商品多图管理的 AJAX 接口（后台编辑页使用）。
 * JSON 输出沿用项目里 CategoryListController 的 @ResponseBody + Gson 方式。
 * 注意：项目未配置 multipartResolver，文件上传必须手动用 commons-fileupload 解析
 * （照搬 AdminAddProductController 的做法，否则 Spring 的 MultipartFile 会是 null）。
 */
@Controller
public class AdminProductImageController {

    @Autowired
    ProductImageService imageService;

    // 查询某商品的图片列表
    @RequestMapping(value = "/admin/productImages", method = RequestMethod.GET,
            produces = "application/json;charset=UTF-8")
    @ResponseBody
    public String list(@RequestParam("pid") String pid) {
        List<ProductImage> images = imageService.listImages(pid);
        return new Gson().toJson(images);
    }

    // 上传一张图片（multipart，手动解析）
    @RequestMapping(value = "/admin/uploadProductImage", method = RequestMethod.POST,
            produces = "application/json;charset=UTF-8")
    @ResponseBody
    public String upload(HttpServletRequest request) {
        Map<String, Object> result = new HashMap<>();
        try {
            DiskFileItemFactory factory = new DiskFileItemFactory();
            ServletFileUpload upload = new ServletFileUpload(factory);
            List<FileItem> items = upload.parseRequest(request);

            String pid = null;
            String savedPath = null;
            for (FileItem item : items) {
                if (item.isFormField()) {
                    if ("pid".equals(item.getFieldName())) {
                        pid = item.getString("UTF-8");
                    }
                } else {
                    String originalName = FilenameUtils.getName(item.getName());
                    if (originalName == null || originalName.isEmpty()) {
                        continue;
                    }
                    // UUID 前缀防止不同商品同名文件互相覆盖
                    String savedName = CommonsUtils.getUUID() + "_" + originalName;
                    String dir = request.getSession().getServletContext().getRealPath("upload");
                    InputStream in = item.getInputStream();
                    OutputStream out = new FileOutputStream(dir + "/" + savedName);
                    IOUtils.copy(in, out);
                    in.close();
                    out.close();
                    item.delete();
                    savedPath = "upload/" + savedName;
                }
            }

            if (pid == null || pid.isEmpty() || savedPath == null) {
                result.put("success", false);
                result.put("msg", "缺少 pid 或文件");
                return new Gson().toJson(result);
            }

            ProductImage img = imageService.addImage(pid, savedPath);
            result.put("success", true);
            result.put("image", img);
        } catch (Exception e) {
            e.printStackTrace();
            result.put("success", false);
            result.put("msg", e.getMessage());
        }
        return new Gson().toJson(result);
    }

    // 删除一张图片
    @RequestMapping(value = "/admin/deleteProductImage", method = RequestMethod.POST,
            produces = "application/json;charset=UTF-8")
    @ResponseBody
    public String delete(@RequestParam("id") String id) {
        Map<String, Object> result = new HashMap<>();
        imageService.deleteImage(id);
        result.put("success", true);
        return new Gson().toJson(result);
    }

    // 设为主图
    @RequestMapping(value = "/admin/setMainProductImage", method = RequestMethod.POST,
            produces = "application/json;charset=UTF-8")
    @ResponseBody
    public String setMain(@RequestParam("id") String id) {
        Map<String, Object> result = new HashMap<>();
        imageService.setMain(id);
        result.put("success", true);
        return new Gson().toJson(result);
    }

    // 拖拽排序：ids 为按新顺序排列、逗号分隔的图片 id
    @RequestMapping(value = "/admin/reorderProductImages", method = RequestMethod.POST,
            produces = "application/json;charset=UTF-8")
    @ResponseBody
    public String reorder(@RequestParam("pid") String pid, @RequestParam("ids") String ids) {
        Map<String, Object> result = new HashMap<>();
        List<String> orderedIds = new ArrayList<>();
        if (ids != null && !ids.isEmpty()) {
            orderedIds = Arrays.asList(ids.split(","));
        }
        imageService.reorder(pid, orderedIds);
        result.put("success", true);
        return new Gson().toJson(result);
    }
}
