package com.example.demo.model;

public class Fragment {
    private int id;
    private int count;


    public Fragment(int id, int count) {
        this.id = id;
        this.count = count;
    }

    public void setId(int id) {
        this.id = id;
    }
    public int getId() {
        return id; }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}
