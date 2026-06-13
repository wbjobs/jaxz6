package ssm.controller.admin;

import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import ssm.service.AdminProductService;

import java.util.HashMap;
import java.util.Map;

@Controller
public class AdminImageDeleteController {

    @Autowired
    AdminProductService service;

    /**
     * AJAX接口：删除单张图片
     */
    @RequestMapping(value = "/adminDeleteImage", method = RequestMethod.POST)
    @ResponseBody
    public String deleteImage(@RequestParam("id") int id) {
        Map<String, Object> result = new HashMap<>();
        try {
            service.deleteImageById(id);
            result.put("success", true);
        } catch (Exception e) {
            e.printStackTrace();
            result.put("success", false);
            result.put("error", e.getMessage());
        }

        Gson gson = new Gson();
        return gson.toJson(result);
    }
}
