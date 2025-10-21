package com.example.demo.model;

public class PackageInclusion {
    private int id;
    private int packageId;
    private String inclusion;

    // Default constructor
    public PackageInclusion() {}

    // Constructor with parameters
    public PackageInclusion(int id, int packageId, String inclusion) {
        this.id = id;
        this.packageId = packageId;
        this.inclusion = inclusion;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPackageId() {
        return packageId;
    }

    public void setPackageId(int packageId) {
        this.packageId = packageId;
    }

    public String getInclusion() {
        return inclusion;
    }

    public void setInclusion(String inclusion) {
        this.inclusion = inclusion;
    }

    @Override
    public String toString() {
        return "PackageInclusion{id=" + id + ", packageId=" + packageId + ", inclusion='" + inclusion + "'}";
    }
}
