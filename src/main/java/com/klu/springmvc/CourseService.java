package com.klu.springmvc;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    @Autowired
    CourseRepository repo;

    public List<Course> getAllCourses(){
        return repo.findAll();
    }

    public void saveCourse(Course c){
        repo.save(c);
    }

    public void deleteCourse(int id){
        repo.deleteById(id);
    }
}