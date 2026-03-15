package com.klu.springmvc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CourseController {

    @Autowired
    CourseService service;

    @GetMapping("/courses")
    public String viewCourses(Model model){
        model.addAttribute("courses", service.getAllCourses());
        return "courses";
    }

    @GetMapping("/add")
    public String addCourseForm(Model model){
        model.addAttribute("course", new Course());
        return "addcourse";
    }

    @PostMapping("/save")
    public String saveCourse(@ModelAttribute Course course){
        service.saveCourse(course);
        return "redirect:/courses";
    }

    @GetMapping("/delete/{id}")
    public String deleteCourse(@PathVariable int id){
        service.deleteCourse(id);
        return "redirect:/courses";
    }
}