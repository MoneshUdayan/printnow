// ===== AuthController.java (updated with session) =====
package com.example.printing.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.printing.model.LocationCheckResponse;
import com.example.printing.model.User;
import com.example.printing.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

	@Autowired
    private  UserRepository userRepository;
    
    @GetMapping("/login")
    public String Userlogin() {
    	return "login";
    }
    
    @GetMapping("/login1")
    public String Userlogin1() {
    	return "login1";
    }
    
    @GetMapping("/signup")
    public String Usersignup(Model model) {
    	model.addAttribute("user", new User());

    	return "signup";
    }
    
    @GetMapping("/signup1")
    public String Usersignup1(Model model) {
    	model.addAttribute("user", new User());

    	return "signup1";
    }

    @PostMapping("/signup-user")
    public String signup(@ModelAttribute User user, Model model) {
    	if(userRepository.findByEmail(user.getEmail()) != null) {
    		model.addAttribute("errors", "Username already exist");
    		return "signup";
    	}
    		userRepository.save(user);
            return "redirect:/login";
    }
    
    @PostMapping("/signup-user1")
    public String signup1(@ModelAttribute User user, Model model) {
    	if(userRepository.findByEmail(user.getEmail()) != null) {
    		model.addAttribute("errors", "Username already exist");
    		return "signup1";
    	}
    		userRepository.save(user);
            return "redirect:/login1";
    }

    @PostMapping("/doLogin")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        User user = userRepository.findByEmail(email);

        if (user != null && user.getPassword().equals(password)) 
        {
            // ✅ Store user in session
            session.setAttribute("loggedInUser", user);
            // Do NOT set inChennai here; it will be set after location check only

            // ✅ Check inChennai flag for regular users
            
            
            // ✅ Check if user is admin
            if ("admin".equals(user.getRole())) {
                return "Home";
            }
            return "Home";
        }

        else
        {
            model.addAttribute("error", "Invalid username or password");
            return "login1";
        }
    }

    @PostMapping("/doLogin1")
    public String login1(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        User user = userRepository.findByEmail(email);

        if (user != null && user.getPassword().equals(password)) 
        {
            // ✅ Store user in session
            session.setAttribute("loggedInUser", user);
            // Do NOT set inChennai here; it will be set after location check only

            // ✅ Check inChennai flag for regular users
            Object inChennaiAttr = session.getAttribute("inChennai");
            boolean inChennai = (inChennaiAttr != null && (Boolean) inChennaiAttr);
            if (inChennai) {
                System.out.println("You are  in in  chennai "+inChennai);
                if ("admin".equals(user.getRole())) {
                    return "redirect:/order";
                }
                return "redirect:/order";
            }
            return "location-denied";
        } else {
            model.addAttribute("error", "Invalid username or password");
            return "login1";
        }
    }

    

    
    
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
    
    @GetMapping("/logout1")
    public String logout1(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
    
    

    @GetMapping("/Home")
    public String admin(HttpSession session) {
        return "Home";
    }
}
