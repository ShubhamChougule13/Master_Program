
package com.tka.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.tka.model.Product;
import com.tka.model.Customer;
import com.tka.service.ProductService;
import com.tka.service.CustomerService;

import jakarta.servlet.http.HttpSession;

@Controller
public class ProductController {

    @Autowired
    ProductService productService;

    @Autowired
    CustomerService customerService;

    // Display all products
    @GetMapping("/products")
    public String getProductPage(Model model) {

        List<Product> products = productService.getAllProducts();

        model.addAttribute("products", products);

        return "products";
    }

    // Display shop page after login
    @GetMapping("/shop")
    public String getShopPage(Model model, HttpSession session) {

        Integer customerId =
                (Integer) session.getAttribute("customerId");

        if (customerId != null) {

            List<Product> products = productService.getAllProducts();

            model.addAttribute("products", products);

            return "shop";
        }

        model.addAttribute("msg", "Please do login first.");

        return "login";
    }

    // Add product to cart
    @GetMapping("/add-to-cart/{pid}")
    public String addToCart(@PathVariable int pid,
                            Model model,
                            HttpSession session) {

        Integer customerId =
                (Integer) session.getAttribute("customerId");

        if (customerId != null) {

            Product product = productService.getProductById(pid);

            if (product == null) {

                model.addAttribute("msg", "Product not found!");

                model.addAttribute("products",
                        productService.getAllProducts());

                return "shop";
            }

            List<Product> cartProducts =
                    (List<Product>) session.getAttribute("cartProducts");

            Map<Integer, Integer> cartQuantities =
                    (Map<Integer, Integer>) session.getAttribute("cartQuantities");

            if (cartProducts == null) {

                cartProducts = new ArrayList<Product>();
            }

            if (cartQuantities == null) {

                cartQuantities = new HashMap<Integer, Integer>();
            }

            if (cartQuantities.containsKey(pid)) {

                int quantity = cartQuantities.get(pid);

                cartQuantities.put(pid, quantity + 1);

            } else {

                cartProducts.add(product);

                cartQuantities.put(pid, 1);
            }

            session.setAttribute("cartProducts", cartProducts);

            session.setAttribute("cartQuantities", cartQuantities);

            model.addAttribute("msg",
                    product.getProductname() + " added to cart successfully!");

            model.addAttribute("products",
                    productService.getAllProducts());

            return "shop";
        }

        model.addAttribute("msg", "Please do login first.");

        return "login";
    }

    // Display cart products
    @GetMapping("/cart")
    public String getCartPage(Model model, HttpSession session) {

        Integer customerId =
                (Integer) session.getAttribute("customerId");

        if (customerId != null) {

            List<Product> cartProducts =
                    (List<Product>) session.getAttribute("cartProducts");

            Map<Integer, Integer> cartQuantities =
                    (Map<Integer, Integer>) session.getAttribute("cartQuantities");

            if (cartProducts == null) {

                cartProducts = new ArrayList<Product>();
            }

            if (cartQuantities == null) {

                cartQuantities = new HashMap<Integer, Integer>();
            }

            double totalCartPrice = 0;

            for (Product product : cartProducts) {

                int quantity = cartQuantities.getOrDefault(
                        product.getPid(), 1);

                totalCartPrice = totalCartPrice
                        + (product.getPrice() * quantity);
            }

            model.addAttribute("cartProducts", cartProducts);

            model.addAttribute("cartQuantities", cartQuantities);

            model.addAttribute("totalCartPrice", totalCartPrice);

            return "cart";
        }

        model.addAttribute("msg", "Please do login first.");

        return "login";
    }

    // Calculate cart price
    double calculateCartPrice(List<Product> cartProducts,
                              Map<Integer, Integer> cartQuantities) {

        double totalPrice = 0;

        for (Product product : cartProducts) {

            int quantity = cartQuantities.getOrDefault(
                    product.getPid(), 1);

            totalPrice = totalPrice
                    + (product.getPrice() * quantity);
        }

        return totalPrice;
    }

    // Increase product quantity
    @GetMapping("/increase-cart/{pid}")
    public String increaseQuantity(@PathVariable int pid,
                                   HttpSession session,
                                   Model model) {

        Integer customerId =
                (Integer) session.getAttribute("customerId");

        if (customerId == null) {

            return "redirect:/login";
        }

        Map<Integer, Integer> cartQuantities =
                (Map<Integer, Integer>) session.getAttribute("cartQuantities");

        if (cartQuantities != null && cartQuantities.containsKey(pid)) {

            int quantity = cartQuantities.get(pid);

            cartQuantities.put(pid, quantity + 1);

            session.setAttribute("cartQuantities", cartQuantities);
        }

        return getCartPage(model, session);
    }

    // Decrease product quantity
    @GetMapping("/decrease-cart/{pid}")
    public String decreaseQuantity(@PathVariable int pid,
                                   HttpSession session,
                                   Model model) {

        Integer customerId =
                (Integer) session.getAttribute("customerId");

        if (customerId == null) {

            return "redirect:/login";
        }

        List<Product> cartProducts =
                (List<Product>) session.getAttribute("cartProducts");

        Map<Integer, Integer> cartQuantities =
                (Map<Integer, Integer>) session.getAttribute("cartQuantities");

        if (cartProducts != null && cartQuantities != null
                && cartQuantities.containsKey(pid)) {

            int quantity = cartQuantities.get(pid);

            if (quantity > 1) {

                cartQuantities.put(pid, quantity - 1);

            } else {

                cartQuantities.remove(pid);

                cartProducts.removeIf(
                        product -> product.getPid() == pid);
            }

            session.setAttribute("cartProducts", cartProducts);

            session.setAttribute("cartQuantities", cartQuantities);
        }

        return getCartPage(model, session);
    }

    // Remove complete product from cart
    @GetMapping("/remove-product-cart/{pid}")
    public String removeProductFromCart(@PathVariable int pid,
                                        HttpSession session,
                                        Model model) {

        Integer customerId =
                (Integer) session.getAttribute("customerId");

        if (customerId == null) {

            return "redirect:/login";
        }

        List<Product> cartProducts =
                (List<Product>) session.getAttribute("cartProducts");

        Map<Integer, Integer> cartQuantities =
                (Map<Integer, Integer>) session.getAttribute("cartQuantities");

        if (cartProducts != null) {

            cartProducts.removeIf(
                    product -> product.getPid() == pid);
        }

        if (cartQuantities != null) {

            cartQuantities.remove(pid);
        }

        session.setAttribute("cartProducts", cartProducts);

        session.setAttribute("cartQuantities", cartQuantities);

        return getCartPage(model, session);
    }

    // Generate bill with customer profile details
    @GetMapping("/pay-now")
    public String generateBill(Model model, HttpSession session) {

        // Get logged-in customer ID
        Integer customerId =
                (Integer) session.getAttribute("customerId");

        if (customerId == null) {

            return "redirect:/login";
        }

        // Fetch customer details from database
        Customer customer =
                customerService.getCustomerById(customerId);

        if (customer == null) {

            return "redirect:/profile";
        }

        // Get cart products
        List<Product> cartProducts =
                (List<Product>) session.getAttribute("cartProducts");

        Map<Integer, Integer> cartQuantities =
                (Map<Integer, Integer>) session.getAttribute("cartQuantities");

        if (cartProducts == null || cartProducts.isEmpty()
                || cartQuantities == null) {

            return "redirect:/cart";
        }

        // Calculate bill total
        double billTotal =
                calculateCartPrice(cartProducts, cartQuantities);

        // Add customer details to model
        model.addAttribute("customer", customer);

        // Add cart details to model
        model.addAttribute("billProducts", cartProducts);

        model.addAttribute("billQuantities", cartQuantities);

        model.addAttribute("billTotal", billTotal);

        // Do not clear cart here.
        // Cart will be cleared after order confirmation.

        return "bill";
    }

    // Confirm and place order
    @PostMapping("/place-order")
    public String placeOrder(HttpSession session,
                             RedirectAttributes redirectAttributes) {

        // Check customer login
        Integer customerId =
                (Integer) session.getAttribute("customerId");

        if (customerId == null) {

            return "redirect:/login";
        }

        // Get cart products
        List<Product> cartProducts =
                (List<Product>) session.getAttribute("cartProducts");

        if (cartProducts == null || cartProducts.isEmpty()) {

            return "redirect:/cart";
        }

        // Clear cart after confirmation
        session.removeAttribute("cartProducts");

        session.removeAttribute("cartQuantities");

        // Add success message
        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Congratulations! Your order has been placed successfully!"
        );

        return "redirect:/products";
    }

}
