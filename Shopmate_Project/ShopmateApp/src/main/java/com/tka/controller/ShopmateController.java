
package com.tka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.tka.model.Product;
import com.tka.service.ProductService;

@Controller
public class ShopmateController {

    @Autowired
    ProductService productService;

    // Display Index Page
    @GetMapping("/")
    public String index() {

        return "index";
    }

    // Display Home Page with Featured Products
    @GetMapping("/home")
    public String home(Model model) {

        List<Product> products = productService.getAllProducts();

        // Display only first 4 products
        if (products.size() > 4) {

            products = products.subList(0, 4);
        }

        model.addAttribute("featuredProducts", products);

        return "home";
    }

    // Display Login Page
    @GetMapping("/login")
    public String login() {

        return "login";
    }

    // Display Register Page
    @GetMapping("/register")
    public String register() {

        return "register";
    }

    // Display Bill Page
    @GetMapping("/bill")
    public String bill() {

        return "bill";
    }

}
