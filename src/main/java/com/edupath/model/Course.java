package com.edupath.model;

import java.time.LocalDate;

public class Course {
    private String id;
    private String courseCode;
    private String name;
    private String description;
    private String level;
    private Double fee;
    private LocalDate startDate;
    private int studentCount;
    private boolean isFull;

    // Constructors
    public Course() {}

    public Course(String id, String courseCode, String name, String description, String level, Double fee, LocalDate startDate, int studentCount, boolean isFull) {
        this.id = id;
        this.courseCode = courseCode;
        this.name = name;
        this.description = description;
        this.level = level;
        this.fee = fee;
        this.startDate = startDate;
        this.studentCount = studentCount;
        this.isFull = isFull;
    }

    // Getters and Setters (Giữ code ngắn gọn, hãy gen thêm getter/setter đầy đủ)
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
    public Double getFee() { return fee; }
    public void setFee(Double fee) { this.fee = fee; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public int getStudentCount() { return studentCount; }
    public void setStudentCount(int studentCount) { this.studentCount = studentCount; }
    public boolean isFull() { return isFull; }
    public void setFull(boolean full) { isFull = full; }
}