package com.example.printing.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.printing.model.Contact;
import com.example.printing.model.LocationCheckResponse;
import com.example.printing.model.User;
import com.example.printing.model.location;
import com.example.printing.repository.ContactRepository;
import com.example.printing.repository.UserRepository;
import com.example.printing.service.LocationService;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {
	private final UserRepository userRepository;
	final ContactRepository contactRepository;

	@Autowired
    HomeController(UserRepository userRepository, ContactRepository contactRepository) {
        this.userRepository = userRepository;
        this.contactRepository = contactRepository;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/contact1")
    public String contact1() {
        return "contact1";
    }
    
    @GetMapping("/about1")
    public String about1() {
        return "about1";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }
    
    @PostMapping("/send-message")
    public String message(@ModelAttribute Contact contact, HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser"); // Get logged-in user from session
        if (user != null) {
            contact.setUser1(user); // set the user before saving
        }

        contactRepository.save(contact);
        model.addAttribute("msg", "Message sent successfully!");
        model.addAttribute("contact", new Contact()); // reset form
        return "contact";
    }

    
    @PostMapping("/send-message1")
    public String message1(@ModelAttribute Contact contact, HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser"); // Get logged-in user from session
        if (user != null) {
            contact.setUser1(user); // set the user before saving
        }

        contactRepository.save(contact);
        model.addAttribute("msg", "Message sent successfully!");
        model.addAttribute("contact", new Contact()); // reset form
        return "contact1";
    }

    @GetMapping("/fragments/{name}.html")
    public String getNavbar(@PathVariable String name) {
    	if(name.equals("navbar")) {
    	System.out.println("You are Not in chennai, So you are running default page: "+name);
    	}
    	else {
        	System.out.println("You are in chennai, So you are running Order page: "+name);

    	}
        return "fragments/" + name;
    }

    
    @GetMapping("/check-location")
    @ResponseBody
    public LocationCheckResponse checkLocation(HttpSession session, location loc) {
        User loggedInUser = (User) session.getAttribute("loggedInUser");
        
        // Admin users can bypass location restrictions
        if (loggedInUser != null && "admin".equals(loggedInUser.getRole())) {
            session.setAttribute("inChennai", true);
            System.out.println("Admin user - Location restriction bypassed");
            return new LocationCheckResponse(true);
        }
        
        String city = LocationService.getCityFromCoordinates(loc.lat, loc.lon);
        loc.setCity(city);

        boolean isChennaiCity = city != null && city.equalsIgnoreCase("Chennai");
        boolean inChennaii = isChennaiCity || ((loc.lat >= 12.8 && loc.lat <= 13.2) && (loc.lon >= 80.0 && loc.lon <= 80.4));

        session.setAttribute("inChennai", Boolean.valueOf(inChennaii));
        			
        System.out.println("You are in Chennai: "+inChennaii);

        return new LocationCheckResponse(inChennaii);
    }
}
