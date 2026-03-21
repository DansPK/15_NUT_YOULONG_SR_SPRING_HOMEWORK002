package sr._5_nut_youlong_sr_spring_homework002.service;


import sr._5_nut_youlong_sr_spring_homework002.models.entity.Course;
import sr._5_nut_youlong_sr_spring_homework002.models.request.CourseRequest;

import java.util.List;
import java.util.Optional;

public interface CourseService {

    List<Course> getAllCourse(Integer page, Integer size);

    Optional<Course> getCourseById(Integer id);

    Course addCourse(CourseRequest courseRequest);

    Optional<Course> updateCourseById(Integer id, CourseRequest courseRequest);

    Boolean deleteCourseById(Integer id);

    Boolean existsCourseById(Integer courseId);

}
