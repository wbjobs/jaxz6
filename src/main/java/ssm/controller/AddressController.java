package ssm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import ssm.entity.Address;
import ssm.entity.User;
import ssm.service.AddressService;
import ssm.utils.CommonsUtils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.io.UnsupportedEncodingException;
import java.util.List;

@RequestMapping("/address")
@Controller
public class AddressController {

    @Autowired
    AddressService addressService;

    //地址列表（管理页）
    @RequestMapping(value = "/list")
    public String list(HttpServletRequest request, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login.jsp";
        }
        List<Address> addressList = addressService.findByUid(user.getUid());
        request.setAttribute("addressList", addressList);
        return "address_list";
    }

    //新增地址页面
    @RequestMapping(value = "/addUI")
    public String addUI(HttpServletRequest request, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login.jsp";
        }
        //from=order 表示来自下单页，新增后应回到下单页
        request.setAttribute("from", request.getParameter("from"));
        return "address_add";
    }

    //新增地址
    @RequestMapping(value = "/add", method = RequestMethod.POST)
    public String add(HttpServletRequest request, HttpSession session) throws UnsupportedEncodingException {
        request.setCharacterEncoding("UTF-8");
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login.jsp";
        }
        String name = request.getParameter("name");
        String telephone = request.getParameter("telephone");
        String address = request.getParameter("address");
        String from = request.getParameter("from");

        String error = validate(name, telephone, address);
        if (error != null) {
            //校验失败，回填已输入内容并返回新增页面
            request.setAttribute("addressError", error);
            request.setAttribute("name", name);
            request.setAttribute("telephone", telephone);
            request.setAttribute("address", address);
            request.setAttribute("from", from);
            return "address_add";
        }

        Address addr = new Address();
        addr.setAid(CommonsUtils.getUUID());
        addr.setUid(user.getUid());
        addr.setName(name);
        addr.setTelephone(telephone);
        addr.setAddress(address);
        addr.setIs_default(isChecked(request.getParameter("is_default")) ? 1 : 0);

        addressService.addAddress(addr);

        if ("order".equals(from)) {
            return "redirect:" + request.getContextPath() + "/orderInfoUI";
        }
        return "redirect:" + request.getContextPath() + "/address/list";
    }

    //编辑地址页面
    @RequestMapping(value = "/editUI")
    public String editUI(HttpServletRequest request, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login.jsp";
        }
        String aid = request.getParameter("aid");
        Address address = addressService.findByAid(aid);
        //属主校验，防止越权访问他人地址
        if (address == null || !user.getUid().equals(address.getUid())) {
            return "redirect:" + request.getContextPath() + "/address/list";
        }
        request.setAttribute("address", address);
        return "address_edit";
    }

    //更新地址
    @RequestMapping(value = "/update", method = RequestMethod.POST)
    public String update(HttpServletRequest request, HttpSession session) throws UnsupportedEncodingException {
        request.setCharacterEncoding("UTF-8");
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login.jsp";
        }
        String aid = request.getParameter("aid");
        String name = request.getParameter("name");
        String telephone = request.getParameter("telephone");
        String address = request.getParameter("address");

        //属主校验
        Address existing = addressService.findByAid(aid);
        if (existing == null || !user.getUid().equals(existing.getUid())) {
            return "redirect:" + request.getContextPath() + "/address/list";
        }

        String error = validate(name, telephone, address);
        if (error != null) {
            request.setAttribute("addressError", error);
            existing.setName(name);
            existing.setTelephone(telephone);
            existing.setAddress(address);
            request.setAttribute("address", existing);
            return "address_edit";
        }

        Address addr = new Address();
        addr.setAid(aid);
        addr.setUid(user.getUid());
        addr.setName(name);
        addr.setTelephone(telephone);
        addr.setAddress(address);
        addr.setIs_default(isChecked(request.getParameter("is_default")) ? 1 : 0);

        addressService.updateAddress(addr);
        return "redirect:" + request.getContextPath() + "/address/list";
    }

    //删除地址
    @RequestMapping(value = "/delete")
    public String delete(HttpServletRequest request, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login.jsp";
        }
        String aid = request.getParameter("aid");
        addressService.deleteAddress(aid, user.getUid());
        return "redirect:" + request.getContextPath() + "/address/list";
    }

    //设为默认地址
    @RequestMapping(value = "/setDefault")
    public String setDefault(HttpServletRequest request, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login.jsp";
        }
        String aid = request.getParameter("aid");
        addressService.setDefault(aid, user.getUid());
        return "redirect:" + request.getContextPath() + "/address/list";
    }

    //后端数据校验：必填项 + 手机号格式
    private String validate(String name, String telephone, String address) {
        if (name == null || name.trim().isEmpty()) {
            return "收货人不能为空";
        }
        if (telephone == null || telephone.trim().isEmpty()) {
            return "手机号不能为空";
        }
        if (!telephone.matches("^1[3-9]\\d{9}$")) {
            return "手机号格式不正确";
        }
        if (address == null || address.trim().isEmpty()) {
            return "收货地址不能为空";
        }
        return null;
    }

    //复选框是否勾选
    private boolean isChecked(String value) {
        return "1".equals(value) || "on".equals(value) || "true".equals(value);
    }
}
