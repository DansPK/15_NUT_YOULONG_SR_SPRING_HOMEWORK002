package sr._5_nut_youlong_sr_spring_homework002.controller;

import org.springframework.http.ResponseEntity;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Course;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Student;
import sr._5_nut_youlong_sr_spring_homework002.models.request.CourseRequest;
import sr._5_nut_youlong_sr_spring_homework002.models.request.StudentRequest;
import sr._5_nut_youlong_sr_spring_homework002.models.response.ApiResponse;

import java.util.List;
import java.util.Optional;

public interface StudentController {
    ResponseEntity<ApiResponse<Optional<Student>>> getStudentById(Integer id);
    ResponseEntity<ApiResponse<Optional<Student>>> updateStudentById(Integer id, StudentRequest studentRequest);
    ResponseEntity<ApiResponse<Void>> deleteStudentById(Integer id);
    ResponseEntity<ApiResponse<List<Student>>> getAllStudent(Integer page, Integer size);
    ResponseEntity<ApiResponse<Student>> addStudent(StudentRequest studentRequest);

}
