package com.edupath.controller;
import com.edupath.model.Course;
import com.edupath.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/course")
public class CourseController {

    @Autowired private CourseService courseService;

    @GetMapping("/list")
    public String listCourses(
            @RequestParam(name = "level", defaultValue = "All") String level,
            @RequestParam(name = "maxFee", required = false) Double maxFee,
            Model model) {
        try {
            List<Course> courses = courseService.getFilteredCourses(level, maxFee);
            model.addAttribute("courses", courses);
            model.addAttribute("currentLevel", level);
            model.addAttribute("currentMaxFee", maxFee);
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Lỗi tải dữ liệu: " + e.getMessage());
        }
        return "course-list";
    }

    @GetMapping("/detail/{courseCode}")
    public String courseDetail(@PathVariable(name = "courseCode") String courseCode, Model model) {
        try {
            Course course = courseService.getCourseByCode(courseCode);
            if (course == null) return "redirect:/course/list";
            model.addAttribute("course", course);
            return "course-detail";
        } catch (Exception e) {
            return "redirect:/course/list";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable(name = "id") String id, Model model) {
        try {
            Course course = courseService.getCourseById(id);
            if (course == null) return "redirect:/course/list";
            model.addAttribute("course", course);
            return "course-form";
        } catch (Exception e) {
            return "redirect:/course/list";
        }
    }

    @PostMapping("/update")
    public String updateCourse(@ModelAttribute(name = "course") Course course) {
        courseService.updateCourse(course);
        return "redirect:/course/list";
    }

    @PostMapping("/delete/{id}")
    public String deleteCourse(@PathVariable(name = "id") String id, RedirectAttributes redirectAttributes) {
        try {
            boolean success = courseService.deleteCourse(id);
            if (!success) {
                redirectAttributes.addFlashAttribute("errorMessage", "Không thể hủy khóa học đã có học viên đăng ký!");
            } else {
                redirectAttributes.addFlashAttribute("successMessage", "Đã xóa khóa học thành công!");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Đã xảy ra lỗi khi xóa!");
        }
        return "redirect:/course/list";
    }
}