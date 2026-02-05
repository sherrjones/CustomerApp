package com.example.CustomerApp.controller;

import com.example.CustomerApp.entity.Customer;
import com.example.CustomerApp.repository.CustomerRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class CustomerController {

    private final CustomerRepository repo;

    public CustomerController(CustomerRepository repo) {
        this.repo = repo;
    }

    // Show page + search
    @GetMapping("/")
    public String index(@RequestParam(value = "q", required = false) String q, Model model) {
        List<Customer> customers;

        if (q != null && !q.trim().isEmpty()) {
            String keyword = q.trim();
            customers = repo.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrPhoneContainingIgnoreCase(
                    keyword, keyword, keyword
            );
        } else {
            customers = repo.findAll();
        }

        model.addAttribute("customer", new Customer());
        model.addAttribute("customers", customers);
        model.addAttribute("isEdit", false);
        model.addAttribute("q", q); // keep search text in input
        return "index";
    }

    // Create
    @PostMapping("/customers")
    public String create(@ModelAttribute Customer customer, RedirectAttributes ra) {

    // phone must contain only digits
    if (!customer.getPhone().matches("[0-9+\\-\\s]+")) {
        ra.addFlashAttribute("errorMsg", "Phone number must contain numbers only.");
        return "redirect:/";
    }

    if (repo.findByEmail(customer.getEmail()).isPresent()) {
        ra.addFlashAttribute("errorMsg", "Email already exists. Please use a different email.");
        return "redirect:/";
    }

    repo.save(customer);
    ra.addFlashAttribute("successMsg", "Customer saved successfully.");
    return "redirect:/";
}


    // Load edit (same page)
    @GetMapping("/customers/{id}/edit")
    public String edit(@PathVariable Long id,
                       @RequestParam(value = "q", required = false) String q,
                       Model model) {

        Customer customer = repo.findById(id).orElseThrow();

        List<Customer> customers;
        if (q != null && !q.trim().isEmpty()) {
            String keyword = q.trim();
            customers = repo.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrPhoneContainingIgnoreCase(
                    keyword, keyword, keyword
            );
        } else {
            customers = repo.findAll();
        }

        model.addAttribute("customer", customer);
        model.addAttribute("customers", customers);
        model.addAttribute("isEdit", true);
        model.addAttribute("q", q);
        return "index";
    }

    // Update
    @PostMapping("/customers/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Customer customer, RedirectAttributes ra) {
        // If changing email, avoid duplicates
        var existing = repo.findByEmail(customer.getEmail());
        if (existing.isPresent() && !existing.get().getId().equals(id)) {
            ra.addFlashAttribute("errorMsg", "Email already exists. Please use a different email.");
            return "redirect:/customers/" + id + "/edit";
        }

        customer.setId(id);
        repo.save(customer);
        ra.addFlashAttribute("successMsg", "Customer updated successfully.");
        return "redirect:/";
    }

    // Delete
    @PostMapping("/customers/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        repo.deleteById(id);
        ra.addFlashAttribute("successMsg", "Customer deleted successfully.");
        return "redirect:/";
    }
}
