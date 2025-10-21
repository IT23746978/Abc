package com.example.demo.service;

import com.example.demo.dao.PackageDAO;
import com.example.demo.model.Package;
import com.example.demo.model.PackageInclusion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PackageService {

    private final PackageDAO packageDAO;
    private final FragmentService fragmentService;

    @Autowired
    public PackageService(PackageDAO packageDAO, FragmentService fragmentService) {
        this.packageDAO = packageDAO;
        this.fragmentService = fragmentService;
    }

    public void savePackage(Package pkg, List<String> inclusions) {
        int packageId = packageDAO.insertPackage(pkg);
        if (packageId != -1) {
            packageDAO.insertInclusions(packageId, inclusions);
        }
        syncFragmentCountWithPackages(); // Sync count exactly after insert
    }

    public Package getPackageById(int id) {
        return packageDAO.getPackageById(id);
    }

    public List<PackageInclusion> getInclusionsForPackage(int packageId) {
        return packageDAO.getInclusionsForPackage(packageId);
    }

    public List<Package> getAllPackages() {
        return packageDAO.getAllPackages();
    }

    public void updatePackage(Package pkg, List<Integer> inclusionIds, List<String> inclusions) {
        packageDAO.updatePackage(pkg);
        packageDAO.updateInclusions(inclusionIds, inclusions);
        syncFragmentCountWithPackages(); // sync if update affects fragment count
    }

    public void deletePackageById(int id) {
        packageDAO.deletePackageById(id);
        syncFragmentCountWithPackages(); // Sync count exactly after delete
    }

    public int getPackageCount() {
        return packageDAO.getPackageCount();
    }

    public void syncFragmentCountWithPackages() {
        int packageCount = getPackageCount();      // get current package count from DB
        fragmentService.setCount(packageCount);   // update fragment count to match
    }
}

