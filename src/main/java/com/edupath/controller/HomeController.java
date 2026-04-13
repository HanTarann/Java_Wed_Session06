package com.edupath.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // Lắng nghe cả 2 đường dẫn: rễ "/" và "/home"
    @GetMapping({"/", "/home"})
    public String home(Model model) {
        // Có thể truyền thêm dữ liệu thống kê tổng quan (Dashboard) vào đây nếu cần
        model.addAttribute("welcomeMessage", "Chào mừng đến với Hệ thống Quản lý Khóa học EDU-PATH");
        return "home"; // Trỏ tới file home.html trong thư mục templates
    }
}