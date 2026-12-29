
package com.tka.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

import com.tka.model.Customer;
import com.tka.service.CustomerService;

@Controller
public class CustomerController {

    @Autowired
    CustomerService customerService;

    // Login Verification
    @PostMapping("/verify-login")
    public String verifyLoginCred(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            Model model,
            HttpSession session) {

        Customer customer =
                customerService.verifyLoginCred(username, password);

        if (customer != null) {

            session.setAttribute("customerId", customer.getCid());

            return "redirect:/home";
        }

        model.addAttribute("msg", "Login failed!");

        return "login";
    }

    // Register Customer
    @PostMapping("/register-customer")
    public String addCustomer(
            @ModelAttribute Customer customer,
            Model model) {

        Customer savedCustomer = customerService.addCustomer(customer);

        if (savedCustomer != null) {

            model.addAttribute("msg",
                    savedCustomer.getCustomername()
                    + " register successfully!");

            return "login";
        }

        model.addAttribute("msg", "Register failed!");

        return "register";
    }

    // Customer Profile
    @GetMapping("/profile")
    public String getCustomerProfile(HttpSession session, Model model) {

        Integer cid = (Integer) session.getAttribute("customerId");

        if (cid == null) {
            return "redirect:/login";
        }

        Customer customer = customerService.getCustomerById(cid);

        if (customer == null) {
            return "redirect:/login";
        }

        model.addAttribute("customer", customer);

        return "profile";
    }

    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/login";
    }
}
