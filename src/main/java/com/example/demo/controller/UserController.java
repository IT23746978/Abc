package com.example.demo.controller;

import com.example.demo.model.Package;
import com.example.demo.model.PackageInclusion;
import com.example.demo.service.PackageService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;

@Controller
    @RequestMapping("/user")
    public class UserController {

        @Autowired
        private PackageService packageService;

        @GetMapping("/pkgDetails")
        public String packageDetails() {
            return "user/pkgDetails";
        }

        @GetMapping("/pkgList")
        public String showPackageList() {
            return "user/pkgList";
        }

    @GetMapping("/pkgListView/{id}")
    public String viewPackageDetails(@PathVariable("id") int id, Model model) {
        Package pkg = packageService.getPackageById(id);
        List<PackageInclusion> inclusions = packageService.getInclusionsForPackage(id);

        model.addAttribute("pkg", pkg);
        model.addAttribute("inclusions", inclusions);

        return "user/pkgListView";
    }
}

