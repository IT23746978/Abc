package com.example.demo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;
import com.example.demo.service.PackageService;
import com.example.demo.model.Package;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/package")
public class PackageController {

    private static final Logger logger = LoggerFactory.getLogger(PackageController.class);

    private final PackageService packageService;

    public PackageController(PackageService packageService) {
        this.packageService = packageService;
    }

    @PostMapping("/save")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> savePackage(
            @RequestParam String name,
            @RequestParam String description,
            @RequestParam int max_persons,
            @RequestParam double price,
            @RequestParam(value = "includes[]") String[] includes) {

        Map<String, Object> response = new HashMap<>();
        try {
            Package pkg = new Package(0, name.trim(), description.trim(), max_persons, price);
            packageService.savePackage(pkg, Arrays.asList(includes));

            response.put("success", true);
            response.put("message", "Package saved successfully!");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Error saving package", e);
            response.put("success", false);
            response.put("message", "Failed to save package.");
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/update")
    public ResponseEntity<String> updatePackage(
            @RequestParam int id,
            @RequestParam String name,
            @RequestParam String description,
            @RequestParam int maxPersons,
            @RequestParam double price,
            @RequestParam("inclusions") List<String> inclusions,
            @RequestParam("inclusionIds") List<Integer> inclusionIds) {

        try {
            Package pkg = new Package(id, name.trim(), description.trim(), maxPersons, price);
            packageService.updatePackage(pkg, inclusionIds, inclusions);
            return ResponseEntity.ok("Package updated successfully.");
        } catch (Exception e) {
            logger.error("Error updating package with ID: " + id, e);
            return new ResponseEntity<>("Failed to update package.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/delete")
    public ResponseEntity<String> deletePackage(@RequestParam int id) {
        try {
            packageService.deletePackageById(id);
            return ResponseEntity.ok("Package deleted successfully.");
        } catch (Exception e) {
            logger.error("Error deleting package with ID: " + id, e);
            return new ResponseEntity<>("Failed to delete package.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
