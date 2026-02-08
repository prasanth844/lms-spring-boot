package com.example.lms.controller;

import com.example.lms.model.Course;
import com.example.lms.model.User;
import com.example.lms.service.CourseService;
import com.example.lms.service.EnrollmentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CourseController {

    private final CourseService courseService;
    private final EnrollmentService enrollmentService;

    public CourseController(CourseService courseService,
                            EnrollmentService enrollmentService) {
        this.courseService = courseService;
        this.enrollmentService = enrollmentService;
    }

    @GetMapping("/courses")
    public String viewCourses(Model model,HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");
        if(user == null){
            return "redirect:/login";
        }
        model.addAttribute("courses", courseService.getAllCourses());
        model.addAttribute("user",user);
        return "courses";
    }

    @PostMapping("/enroll")
    public String enrollCourse(
            @RequestParam("courseId") Long courseId,
            HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        // 1️⃣ Not logged in
        if (user == null) {
            return "redirect:/login";
        }

        // 2️⃣ Role check (THIS WAS MISSING / WRONG)
        if (!"STUDENT".equals(user.getRole())) {
            return "redirect:/dashboard";
        }

        Course course = courseService.findById(courseId);

        if (course != null) {
            enrollmentService.enroll(user, course);
        }

        return "redirect:/dashboard";
    }



    @PostMapping("courses/add")
    public String addCourse(@RequestParam String title, String description, HttpSession session) {
        User user = (User) session.getAttribute("loggedUser");
        if (user == null || "ADMIN".equals(user.getRole())) {
            return "redirect:/login";
        }
        courseService.saveCourse(new Course(title, description));
        return "redirect:/courses";
    }
}
