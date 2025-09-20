package com.example.employee_management_mongodb.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.employee_management_mongodb.Model.Employee;
import com.example.employee_management_mongodb.Repository.EmployeeRepository;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeRepository repo;

    // Show form
    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "index"; // your HTML file
    }

    // Handle form submission
    @PostMapping("/save")
    public String saveForm(@ModelAttribute("employee") Employee employee, RedirectAttributes redirectAttrs) {
        repo.save(employee);
        redirectAttrs.addFlashAttribute("success", "Employee saved successfully!");
        return "redirect:/employees/add"; // redirect back to the same form
    }
}
