package com.example.dormitory.model;

public class Dormitory {
    private Long id;
    private String building;
    private String roomNo;
    private Integer capacity;

    public Dormitory() {
    }

    public Dormitory(Long id, String building, String roomNo, Integer capacity) {
        this.id = id;
        this.building = building;
        this.roomNo = roomNo;
        this.capacity = capacity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBuilding() {
        return building;
    }

    public void setBuilding(String building) {
        this.building = building;
    }

    public String getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(String roomNo) {
        this.roomNo = roomNo;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }
}
