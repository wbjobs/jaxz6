package ssm.controller.admin;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import ssm.entity.Product;
import ssm.entity.ProductImage;
import ssm.service.AdminProductService;

import javax.servlet.http.HttpServletRequest;
import java.io.BufferedReader;
import java.util.HashMap;
import java.util.Map;

@Controller
public class AdminImageSortController {

    @Autowired
    AdminProductService service;

    /**
     * AJAX接口：更新图片排序和主图标记
     * 请求体JSON格式: [{"id":1,"sort_order":0,"is_primary":1}, ...]
     */
    @RequestMapping(value = "/adminUpdateImageSort", method = RequestMethod.POST)
    @ResponseBody
    public String updateImageSort(HttpServletRequest request) {
        Map<String, Object> result = new HashMap<>();
        Gson gson = new Gson();
        try {
            // 读取请求体
            BufferedReader reader = request.getReader();
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
            String jsonStr = sb.toString();

            JsonArray jsonArray = gson.fromJson(jsonStr, JsonArray.class);

            for (JsonElement element : jsonArray) {
                JsonObject obj = element.getAsJsonObject();
                ProductImage img = new ProductImage();
                img.setId(obj.get("id").getAsInt());
                img.setSort_order(obj.get("sort_order").getAsInt());
                img.setIs_primary(obj.get("is_primary").getAsInt());
                service.updateImage(img);
            }

            // 同时更新product表的pimage字段为主图路径
            if (jsonArray.size() > 0) {
                for (JsonElement element : jsonArray) {
                    JsonObject obj = element.getAsJsonObject();
                    if (obj.get("is_primary").getAsInt() == 1) {
                        // 需要获取这张图片的路径来更新product.pimage
                        // 通过pid查找商品并更新
                        String pid = obj.get("pid").getAsString();
                        String imagePath = obj.get("image_path").getAsString();
                        Product product = service.findProductById(pid);
                        if (product != null) {
                            product.setPimage(imagePath);
                            service.updateProduct(product);
                        }
                        break;
                    }
                }
            }

            result.put("success", true);
        } catch (Exception e) {
            e.printStackTrace();
            result.put("success", false);
            result.put("error", e.getMessage());
        }

        return gson.toJson(result);
    }
}
