package sr._5_nut_youlong_sr_spring_homework002.controller;

import org.springframework.http.ResponseEntity;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Course;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Instructor;
import sr._5_nut_youlong_sr_spring_homework002.models.request.CourseRequest;
import sr._5_nut_youlong_sr_spring_homework002.models.request.InstructorRequest;
import sr._5_nut_youlong_sr_spring_homework002.models.response.ApiResponse;

import java.util.List;
import java.util.Optional;

public interface CourseController {
    ResponseEntity<ApiResponse<Optional<Course>>> getCourseById(Integer id);
    ResponseEntity<ApiResponse<Optional<Course>>> updateCourseById(Integer id, CourseRequest courseRequest);
    ResponseEntity<ApiResponse<Void>> deleteCourseById(Integer id);
    ResponseEntity<ApiResponse<List<Course>>> getAllCourse(Integer page, Integer size);
    ResponseEntity<ApiResponse<Course>> addCourse(CourseRequest courseRequest);


}
