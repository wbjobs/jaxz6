package ssm.controller;

import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import ssm.entity.Address;
import ssm.entity.User;
import ssm.service.AddressService;
import ssm.utils.CommonsUtils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.regex.Pattern;

@RequestMapping("/address")
@Controller
public class AddressController {

    @Autowired
    AddressService addressService;

    // 手机号正则：中国大陆11位手机号
    private static final Pattern PHONE_PATTERN = Pattern.compile("^1[3-9]\\d{9}$");

    /**
     * 地址列表页
     */
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    public String list(HttpSession session, HttpServletRequest request) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login.jsp";
        }
        List<Address> addressList = addressService.findAllByUid(user.getUid());
        request.setAttribute("addressList", addressList);
        return "/address_list";
    }

    /**
     * 新增地址
     */
    @RequestMapping(value = "/add", method = RequestMethod.POST)
    public String add(HttpServletRequest request, HttpSession session) throws UnsupportedEncodingException {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login.jsp";
        }

        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String telephone = request.getParameter("telephone");
        String address = request.getParameter("address");
        String isDefaultStr = request.getParameter("isDefault");

        // 必填校验
        if (name == null || name.trim().isEmpty()) {
            request.setAttribute("addError", "收货人姓名不能为空");
            return list(session, request);
        }
        if (telephone == null || telephone.trim().isEmpty()) {
            request.setAttribute("addError", "手机号不能为空");
            return list(session, request);
        }
        if (!PHONE_PATTERN.matcher(telephone.trim()).matches()) {
            request.setAttribute("addError", "手机号格式不正确");
            return list(session, request);
        }
        if (address == null || address.trim().isEmpty()) {
            request.setAttribute("addError", "详细地址不能为空");
            return list(session, request);
        }

        Address addr = new Address();
        addr.setAid(CommonsUtils.getUUID());
        addr.setName(name.trim());
        addr.setTelephone(telephone.trim());
        addr.setAddress(address.trim());
        addr.setUid(user.getUid());

        int isDefault = "1".equals(isDefaultStr) ? 1 : 0;
        addr.setIs_default(isDefault);

        if (isDefault == 1) {
            addressService.setDefaultAddress(addr.getAid(), user.getUid());
        }
        addressService.addAddress(addr);

        return "redirect:/address/list";
    }

    /**
     * 修改地址
     */
    @RequestMapping(value = "/update", method = RequestMethod.POST)
    public String update(HttpServletRequest request, HttpSession session) throws UnsupportedEncodingException {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login.jsp";
        }

        request.setCharacterEncoding("UTF-8");

        String aid = request.getParameter("aid");
        String name = request.getParameter("name");
        String telephone = request.getParameter("telephone");
        String address = request.getParameter("address");

        // 必填校验
        if (name == null || name.trim().isEmpty()) {
            request.setAttribute("updateError", "收货人姓名不能为空");
            return list(session, request);
        }
        if (telephone == null || telephone.trim().isEmpty()) {
            request.setAttribute("updateError", "手机号不能为空");
            return list(session, request);
        }
        if (!PHONE_PATTERN.matcher(telephone.trim()).matches()) {
            request.setAttribute("updateError", "手机号格式不正确");
            return list(session, request);
        }
        if (address == null || address.trim().isEmpty()) {
            request.setAttribute("updateError", "详细地址不能为空");
            return list(session, request);
        }

        Address addr = new Address();
        addr.setAid(aid);
        addr.setName(name.trim());
        addr.setTelephone(telephone.trim());
        addr.setAddress(address.trim());

        addressService.updateAddress(addr);

        return "redirect:/address/list";
    }

    /**
     * 删除地址
     */
    @RequestMapping(value = "/delete", method = RequestMethod.GET)
    public String delete(HttpServletRequest request, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login.jsp";
        }
        String aid = request.getParameter("aid");
        if (aid != null && !aid.isEmpty()) {
            addressService.deleteAddress(aid);
        }
        return "redirect:/address/list";
    }

    /**
     * 设为默认地址
     */
    @RequestMapping(value = "/setDefault", method = RequestMethod.GET)
    public String setDefault(HttpServletRequest request, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login.jsp";
        }
        String aid = request.getParameter("aid");
        if (aid != null && !aid.isEmpty()) {
            addressService.setDefaultAddress(aid, user.getUid());
        }
        return "redirect:/address/list";
    }

    /**
     * 下单前选择地址页
     */
    @RequestMapping(value = "/chooseForOrder", method = RequestMethod.GET)
    public String chooseForOrder(HttpSession session, HttpServletRequest request) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login.jsp";
        }
        List<Address> addressList = addressService.findAllByUid(user.getUid());
        request.setAttribute("addressList", addressList);
        return "/address_choose";
    }

    /**
     * JSON接口：获取用户所有地址（AJAX用）
     */
    @ResponseBody
    @RequestMapping(value = "/findAllByUid", method = RequestMethod.GET)
    public String findAllByUid(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "[]";
        }
        List<Address> addressList = addressService.findAllByUid(user.getUid());
        Gson gson = new Gson();
        return gson.toJson(addressList);
    }
}
