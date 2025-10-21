package com.example.demo.dao;

import com.example.demo.model.Package;
import com.example.demo.model.PackageInclusion;
import com.example.demo.util.DBConnection;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PackageDAO {

    // Insert a new package into the packages table
    public int insertPackage(Package pkg) {
        String sql = "INSERT INTO packages (name, description, max_persons, price) VALUES (?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection()) {
            PreparedStatement stmt = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setString(1, pkg.getName());
            stmt.setString(2, pkg.getDescription());
            stmt.setInt(3, pkg.getMaxPersons());
            stmt.setDouble(4, pkg.getPrice());
            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected > 0) {
                ResultSet generatedKeys = stmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);  // Return the generated package ID
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;  // Return -1 if insertion failed
    }

    // Insert inclusions for a specific package
    public void insertInclusions(int packageId, List<String> inclusions) {
        String sql = "INSERT INTO package_inclusions (package_id, inclusion) VALUES (?, ?)";
        try (Connection connection = DBConnection.getConnection()) {
            PreparedStatement stmt = connection.prepareStatement(sql);
            for (String inclusion : inclusions) {
                stmt.setInt(1, packageId);
                stmt.setString(2, inclusion);
                stmt.addBatch();  // Add to batch
            }
            stmt.executeBatch();  // Execute all the batch inserts
        } catch (SQLException e) {
            e.printStackTrace();

        }
    }

    // Get package by its ID
    public Package getPackageById(int packageId) {
        String sql = "SELECT * FROM packages WHERE id = ?";
        try (Connection connection = DBConnection.getConnection()) {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, packageId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String name = rs.getString("name");
                String description = rs.getString("description");
                int maxPersons = rs.getInt("max_persons");
                double price = rs.getDouble("price");
                return new Package(packageId, name, description, maxPersons, price);
            }
        } catch (SQLException e) {
            e.printStackTrace();

        }
        return null;  // Return null if package not found
    }

    // Get inclusions for a specific package by package ID
    public List<PackageInclusion> getInclusionsForPackage(int packageId) {
        List<PackageInclusion> inclusions = new ArrayList<>();
        String sql = "SELECT * FROM package_inclusions WHERE package_id = ?";
        try (Connection connection = DBConnection.getConnection()) {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, packageId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String inclusion = rs.getString("inclusion");
                inclusions.add(new PackageInclusion(id, packageId, inclusion));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Handle exception (e.g., log or rethrow)
        }
        return inclusions;
    }

    // Get all packages (for displaying in a list or table)
    public List<Package> getAllPackages() {
        List<Package> packages = new ArrayList<>();
        String sql = "SELECT * FROM packages";
        try (Connection connection = DBConnection.getConnection()) {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String description = rs.getString("description");
                int maxPersons = rs.getInt("max_persons");
                double price = rs.getDouble("price");
                packages.add(new Package(id, name, description, maxPersons, price));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Handle exception (e.g., log or rethrow)
        }
        return packages;
    }

    public void updatePackage(Package pkg) {
        String sql = "UPDATE packages SET name=?, description=?, max_persons=?, price=? WHERE id=?";
        try (Connection connection = DBConnection.getConnection()) {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, pkg.getName());
            stmt.setString(2, pkg.getDescription());
            stmt.setInt(3, pkg.getMaxPersons());
            stmt.setDouble(4, pkg.getPrice());
            stmt.setInt(5, pkg.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateInclusions(List<Integer> inclusionIds, List<String> inclusionTexts) {
        String sql = "UPDATE package_inclusions SET inclusion=? WHERE id=?";
        try (Connection connection = DBConnection.getConnection()) {
            PreparedStatement stmt = connection.prepareStatement(sql);
            for (int i = 0; i < inclusionIds.size(); i++) {
                stmt.setString(1, inclusionTexts.get(i));
                stmt.setInt(2, inclusionIds.get(i));
                stmt.addBatch();
            }
            stmt.executeBatch();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletePackageById(int id) {
        String sql = "DELETE FROM packages WHERE id=?";
        try (Connection connection = DBConnection.getConnection()) {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public int getPackageCount() {
        String sql = "SELECT COUNT(*) AS total FROM packages";  // Adjust table name if needed
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }



}
