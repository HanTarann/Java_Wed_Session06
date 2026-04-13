package com.edupath.service;

import com.edupath.model.Course;
import com.edupath.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {

    @Autowired
    private CourseRepository repository;

    public List<Course> getFilteredCourses(String level, Double maxFee) {
        return repository.findAll().stream()
                .filter(c -> (level == null || level.isEmpty() || level.equalsIgnoreCase("All") || c.getLevel().equalsIgnoreCase(level)))
                .filter(c -> (maxFee == null || c.getFee() <= maxFee))
                .collect(Collectors.toList());
    }

    public Course getCourseByCode(String code) {
        return repository.findAll().stream()
                .filter(c -> c.getCourseCode().equals(code))
                .findFirst()
                .orElse(null);
    }

    public Course getCourseById(String id) {
        return repository.findAll().stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void updateCourse(Course updatedCourse) {
        Course existing = getCourseById(updatedCourse.getId());
        if (existing != null) {
            existing.setFee(updatedCourse.getFee());
            existing.setStartDate(updatedCourse.getStartDate());
        }
    }

    public boolean deleteCourse(String id) {
        Course course = getCourseById(id);
        if (course != null) {
            if (course.getStudentCount() > 0) {
                return false; // Lỗi: có học viên
            }
            repository.findAll().remove(course);
            return true;
        }
        return false;
    }
}