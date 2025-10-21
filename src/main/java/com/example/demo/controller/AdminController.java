package com.example.demo.controller;

import com.example.demo.model.Admin;
import com.example.demo.model.Package;
import com.example.demo.model.PackageInclusion;
import com.example.demo.service.AdminService;
import com.example.demo.service.PackageService;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private PackageService packageService;
    private AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/dashboard")
    public String adminDashboard(HttpSession session, Model model) {
        int packageCount = packageService.getPackageCount();
        model.addAttribute("packageCount", packageCount);

        String adminName = (String) session.getAttribute("adminName"); // 🟢 retrieve full name
        model.addAttribute("adminName", adminName);

        return "admin/dashboard";
    }

    @GetMapping("/package")
    public String getPackage() {
        return "admin/package";
    }

    @GetMapping("/packageForm")
    public String showPackageForm() {
        return "admin/packageForm";
    }

    @GetMapping("/packageList")
    public String showPackageList() {
        return "admin/packageList";
    }


    @GetMapping("/packageListView/{id}")
    public String viewPackageDetails(@PathVariable("id") int id, Model model) {
        Package pkg = packageService.getPackageById(id);
        List<PackageInclusion> inclusions = packageService.getInclusionsForPackage(id);

        model.addAttribute("pkg", pkg);
        model.addAttribute("inclusions", inclusions);

        return "admin/packageListView";
    }


    @GetMapping("/packageListUpdate/{id}")
    public String updatePackageDetails(@PathVariable("id") int id, Model model) {
        Package pkg = packageService.getPackageById(id);
        List<PackageInclusion> inclusions = packageService.getInclusionsForPackage(id);

        model.addAttribute("pkg", pkg);
        model.addAttribute("inclusions", inclusions);

        return "admin/packageListUpdate"; // Match the actual Thymeleaf template path
    }

    @GetMapping("/packageListDelete/{id}")
    public String deletePackageDetails(@PathVariable("id") int id, Model model) {
        Package pkg = packageService.getPackageById(id);
        List<PackageInclusion> inclusions = packageService.getInclusionsForPackage(id);

        model.addAttribute("pkg", pkg);
        model.addAttribute("inclusions", inclusions);

        return "admin/packageListDelete"; // Match the actual Thymeleaf template path
    }

    @GetMapping("/packageDetails")
    public String PackageList() {
        return "admin/packageDetails";
    }

    @GetMapping("/adminDetails")
    public String adminDetails(HttpSession session, Model model) {
        String email = (String) session.getAttribute("user");
        if (email == null) {
            return "redirect:/loginform";  // Redirect to login if not logged in
        }
        Admin admin = adminService.getAdminByEmail(email);
        model.addAttribute("admin", admin);
        return "admin/adminDetails";  // Thymeleaf template name without `.html`
    }

}

