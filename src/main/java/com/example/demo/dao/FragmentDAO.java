package com.example.demo.dao;

import com.example.demo.util.DBConnection;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class FragmentDAO {

    // Get the current count from the fragment_state table
    public int getCurrentCount() {
        String sql = "SELECT count FROM fragment_state WHERE id = 1";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("count");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }


    public void updateCount(int newCount) {
        String sql = "UPDATE fragment_state SET count = ? WHERE id = 1";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, newCount);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            // Log or rethrow if needed
        }
    }

    public List<Integer> getAllPackageIds() {
        List<Integer> ids = new ArrayList<>();
        String sql = "SELECT id FROM packages ORDER BY id ASC";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                ids.add(rs.getInt("id"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ids;
    }

}