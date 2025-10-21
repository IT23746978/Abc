package com.example.demo.service;

import com.example.demo.dao.FragmentDAO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FragmentService {

    private final FragmentDAO dao;

    public FragmentService(FragmentDAO dao) {
        this.dao = dao;
    }

    public int getCount() {
        return dao.getCurrentCount();
    }

    public void setCount(int count) {
        dao.updateCount(count);
    }

    // In FragmentService.java
    public List<Integer> getAllPackageIds() {
        return dao.getAllPackageIds();
    }

}

