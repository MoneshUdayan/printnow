package com.example.printing.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.printing.model.Order;
import com.example.printing.model.User;
import com.example.printing.repository.OrderRepository;
import com.example.printing.repository.UserRepository;
import com.example.printing.service.EmailService;

import jakarta.servlet.http.HttpSession;

@Controller
public class OrderController {

    @Autowired
    private final UserRepository userRepository;
    @Autowired
    private final OrderRepository orderRepository;
    @Autowired
    private final EmailService emailService;
    @Autowired
    private final Cloudinary cloudinary;

    @Value("${admin.email}")
    private String adminEmail;

    public OrderController(UserRepository userRepository,
                           OrderRepository orderRepository,
                           EmailService emailService,
                           Cloudinary cloudinary) {
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
        this.emailService = emailService;
        this.cloudinary = cloudinary;
    }

    private static final String UPLOAD_DIR = "uploads";

    @GetMapping("/order")
    public String orderPage(HttpSession session, Model model) {
        User loggedInUser = (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/login";
        }

        if ("admin".equals(loggedInUser.getRole())) {
            session.setAttribute("inChennai", true);
            List<Order> recentOrders = orderRepository.findAllOrdersOrderByIdDesc();
            if (recentOrders.size() > 2) {
                recentOrders = recentOrders.subList(0, 2);
            }
            model.addAttribute("recentOrders", recentOrders);
            model.addAttribute("totalOrders", orderRepository.count());
            return "Home1";
        }

        return "Home1";
    }

    @GetMapping("/Order")
    public String orderForm() {
        return "order";
    }

    @GetMapping("/admin")
    public String adminPage(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null || !"admin".equals(user.getRole())) {
            return "redirect:/login";
        }

        List<Order> orders = orderRepository.findAllOrdersOrderByIdDesc();
        model.addAttribute("orders", orders);
        return "admin";
    }

    @GetMapping("/admin/user-orders")
    public String adminUserOrders(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null || !"admin".equals(user.getRole())) {
            return "redirect:/login";
        }

        List<User> users = userRepository.findAll();
        List<Order> orders = orderRepository.findAllOrdersOrderByIdDesc();
        long adminUsers = users.stream().filter(u -> "admin".equals(u.getRole())).count();
        long regularUsers = users.stream().filter(u -> "user".equals(u.getRole())).count();

        model.addAttribute("users", users);
        model.addAttribute("orders", orders);
        model.addAttribute("totalUsers", users.size());
        model.addAttribute("totalOrders", orders.size());
        model.addAttribute("adminUsersCount", adminUsers);
        model.addAttribute("regularUsersCount", regularUsers);

        return "admin-user-orders";
    }

    @PostMapping("/submitOrder")
    public String submitOrder(@RequestParam("paperSize") String paperSize,
                              @RequestParam("quality") String quality,
                              @RequestParam("file") MultipartFile file,
                              @RequestParam("name") String name,
                              @RequestParam("address") String address,
                              @RequestParam("phoneNo") String phoneNo,
                              @RequestParam("description") String description,
                              @RequestParam("copies") String copies,
                              @RequestParam("color") String color,
                              @RequestParam("layout") String layout,
                              HttpSession session,
                              Model model) {

        User loggedInUser = (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/login1";
        }

        try {
        	
        	System.out.println("Content Type: " + file.getContentType());
        	System.out.println("Original File Name: " + file.getOriginalFilename());
        	

            // Upload to Cloudinary
            Map uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
            String fileUrl = (String) uploadResult.get("secure_url");

            Order order = new Order();
            order.setPaperSize(paperSize);
            order.setQuality(quality);
            order.setFilePath(fileUrl);
            order.setName(name);
            order.setAddress(address);
            order.setPhoneNo(phoneNo);
            order.setDescription(description);
            order.setCopies(copies);
            order.setColor(color);
            order.setLayout(layout);
            order.setUser(loggedInUser);

            orderRepository.save(order);

            String subject = "New Print Order Submitted";
            String body = "New order details:\n" +
                    "Name: " + name + "\n" +
                    "Email: " + loggedInUser.getEmail() + "\n" +
                    "Phone: " + phoneNo + "\n" +
                    "Address: " + address + "\n" +
                    "Paper Size: " + paperSize + "\n" +
                    "Quality: " + quality + "\n" +
                    "Description: " + description + "\n" +
                    "Copies: " + copies + "\n" +
                    "Color: " + color + "\n" +
                    "Layout: " + layout + "\n" +
                    "File: " + file.getOriginalFilename();

			
			  emailService.sendOrderNotification(adminEmail, subject, body);
            model.addAttribute("msg", "Order submitted successfully!");

        } catch (Exception e) {
            model.addAttribute("msg", "Failed to submit order: " + e.getMessage());
        }

        return "order";
    }

    @GetMapping("/pop")
    public String popup() {
        return "popup";
    }

    @PostMapping("/admin/complete-order")
    public String completeOrder(@RequestParam Long orderId, HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null || !"admin".equals(user.getRole())) {
            return "redirect:/login";
        }

        Order order = orderRepository.findById(orderId).orElse(null);
        if (order != null) {
            order.setStatus("Completed");
            orderRepository.save(order);
        }
        return "redirect:/admins";
    }

    @GetMapping("/admins")
    public String adminsRedirect(HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null || !"admin".equals(user.getRole())) {
            return "redirect:/login";
        }
        return "redirect:/admin/user-orders";
    }
}
