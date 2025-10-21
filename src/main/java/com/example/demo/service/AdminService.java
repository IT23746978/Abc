package com.example.demo.service;

import com.example.demo.dao.AdminDAO;
import com.example.demo.model.Admin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    private final AdminDAO adminDAO;

    @Autowired
    public AdminService(AdminDAO adminDAO) {
        this.adminDAO = adminDAO;
    }

    public boolean authenticate(String email, String password) {
        return adminDAO.findByEmailAndPassword(email, password) != null;
    }

    public void registerUser(String firstname, String lastname, String email, String password) {
        adminDAO.insertUser(new Admin(0, firstname, lastname, email, password));
    }
    public Admin getAdminByEmail(String email) {
        return adminDAO.findByEmail(email);
    }

}
