package org.example.springboot.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.springboot.bean.Admin;
import org.example.springboot.bean.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import javax.servlet.http.HttpSession;
import java.sql.Array;
import java.util.ArrayList;

@Slf4j
@Controller
public class AdminController {

    @PostMapping("/login")
    public String login(Admin admin, HttpSession session, Model model) {

        if (StringUtils.hasText(admin.getName()) && "666".equals(admin.getPassword())) {

            session.setAttribute("loginAdmin", admin);

            //合法
            //重定向防止刷新页面表单重复提交
            //这是manager.html表示要找Controller的映射路径
            return "redirect:/manage.html";
        } else {
            model.addAttribute("msg", "账号/用户名错误");
            return "adminLogin";
        }
    }

    @GetMapping("/manage.html")
    public String mainPage(Model model, HttpSession session) {

        log.info("进入 mainPage()");

        ArrayList<User> users = new ArrayList<>();
        users.add(new User(1, "关羽", "666"));
        users.add(new User(2, "刘备", "666"));
        users.add(new User(3, "张飞", "666"));
        model.addAttribute("users", users);

        return "manage";

//        Object loginAdmin = session.getAttribute("loginAdmin");
//        if (null != loginAdmin) {
//
//            ArrayList<User> users = new ArrayList<>();
//            users.add(new User(1, "关羽", "666"));
//            users.add(new User(2, "刘备", "666"));
//            users.add(new User(3, "张飞", "666"));
//            model.addAttribute("users", users);
//            return "manage";
//        } else {
//            model.addAttribute("msg", "你没有登录");
//            return "adminLogin";
//        }
    }
}
