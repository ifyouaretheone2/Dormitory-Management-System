package com.example.dormitory.model;

public class Student {
    private Long id;
    private String name;
    private String studentNo;
    private Long dormitoryId;

    public Student() {
    }

    public Student(Long id, String name, String studentNo, Long dormitoryId) {
        this.id = id;
        this.name = name;
        this.studentNo = studentNo;
        this.dormitoryId = dormitoryId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStudentNo() {
        return studentNo;
    }

    public void setStudentNo(String studentNo) {
        this.studentNo = studentNo;
    }

    public Long getDormitoryId() {
        return dormitoryId;
    }

    public void setDormitoryId(Long dormitoryId) {
        this.dormitoryId = dormitoryId;
    }
}
