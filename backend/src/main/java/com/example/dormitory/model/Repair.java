package com.example.dormitory.model;

public class Repair {
    private Long id;
    private Long dormitoryId;
    private String item;
    private String status;

    public Repair() {
    }

    public Repair(Long id, Long dormitoryId, String item, String status) {
        this.id = id;
        this.dormitoryId = dormitoryId;
        this.item = item;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getDormitoryId() {
        return dormitoryId;
    }

    public void setDormitoryId(Long dormitoryId) {
        this.dormitoryId = dormitoryId;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
