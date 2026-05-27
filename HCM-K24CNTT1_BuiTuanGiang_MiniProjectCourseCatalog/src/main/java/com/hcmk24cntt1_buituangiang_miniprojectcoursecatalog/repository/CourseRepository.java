package com.hcmk24cntt1_buituangiang_miniprojectcoursecatalog.repository;


import com.hcmk24cntt1_buituangiang_miniprojectcoursecatalog.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository
        extends JpaRepository<Course,Long> {

}
