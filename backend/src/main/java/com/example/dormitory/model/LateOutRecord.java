package com.example.dormitory.model;

public class LateOutRecord {
    private Long id;
    private Long studentId;
    private String recordTime;
    private String reason;
    private String type;
    private Boolean isCleared;

    public LateOutRecord() {
    }

    public LateOutRecord(Long id, Long studentId, String recordTime, String reason, String type, Boolean isCleared) {
        this.id = id;
        this.studentId = studentId;
        this.recordTime = recordTime;
        this.reason = reason;
        this.type = type;
        this.isCleared = isCleared;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getRecordTime() {
        return recordTime;
    }

    public void setRecordTime(String recordTime) {
        this.recordTime = recordTime;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Boolean getIsCleared() {
        return isCleared;
    }

    public void setIsCleared(Boolean isCleared) {
        this.isCleared = isCleared;
    }
}
