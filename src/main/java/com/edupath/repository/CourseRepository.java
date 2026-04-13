package com.edupath.repository;

import com.edupath.model.Course;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepository {
    private List<Course> courses = new ArrayList<>();

    public CourseRepository() {
        // Hardcode 5 khóa học
        courses.add(new Course("1", "IELTS-6.5", "IELTS Mastery 6.5", "Lộ trình cam kết đầu ra 6.5+", "Advanced", 6500000.0, LocalDate.of(2024, 5, 10), 15, true));
        courses.add(new Course("2", "TOEIC-500", "TOEIC Foundation", "Xây dựng gốc tiếng Anh, luyện đề TOEIC", "Beginner", 3000000.0, LocalDate.of(2024, 6, 1), 5, false));
        courses.add(new Course("3", "COM-INT", "Giao tiếp Trung Cấp", "Giao tiếp phản xạ công sở", "Intermediate", 4500000.0, LocalDate.of(2024, 5, 20), 0, false));
        courses.add(new Course("4", "IELTS-5.0", "IELTS Foundation 5.0", "Làm quen format đề thi IELTS", "Intermediate", 5000000.0, LocalDate.of(2024, 5, 15), 10, false));
        courses.add(new Course("5", "KID-ENG", "Tiếng Anh Trẻ Em", "Tiếng Anh qua trò chơi", "Beginner", 2500000.0, LocalDate.of(2024, 6, 10), 20, true));
    }

    public List<Course> findAll() {
        return courses;
    }
}