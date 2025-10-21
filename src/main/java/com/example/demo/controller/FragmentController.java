package com.example.demo.controller;

import com.example.demo.service.FragmentService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
@RequestMapping("/api")
public class FragmentController {

    private final FragmentService service;

    public FragmentController(FragmentService service) {
        this.service = service;
    }

    @ResponseBody
    @GetMapping("/fragment-count")
    public int getCount() {
        return service.getCount();
    }


    @GetMapping("/fragment-html")
    public String getFragmentHtml(@RequestParam("packageId") int packageId, Model model) {
        model.addAttribute("id", packageId);
        return "admin/packageList :: fragment(id=${id})";
    }

    @GetMapping("/fragment2-html")
    public String getFragment2Html(@RequestParam("packageId") int packageId, Model model) {
        model.addAttribute("id", packageId);
        return "user/pkgList :: fragment(id=${id})";
    }

    @GetMapping("/fragment-ids")
    @ResponseBody
    public List<Integer> getPackageIds() {
        return service.getAllPackageIds();
    }

}


