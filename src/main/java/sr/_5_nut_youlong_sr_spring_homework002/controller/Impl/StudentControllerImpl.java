package sr._5_nut_youlong_sr_spring_homework002.controller.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Description;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sr._5_nut_youlong_sr_spring_homework002.controller.StudentController;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Student;
import sr._5_nut_youlong_sr_spring_homework002.models.request.StudentRequest;
import sr._5_nut_youlong_sr_spring_homework002.models.response.ApiResponse;
import sr._5_nut_youlong_sr_spring_homework002.service.StudentService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentControllerImpl implements StudentController {

    StudentService studentService;
    @Override
    public ResponseEntity<ApiResponse<Optional<Student>>> getStudentById(Integer id) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResponse<Optional<Student>>> updateStudentById(Integer id, StudentRequest studentRequest) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResponse> deleteStudentById(Integer id) {
        return null;
    }


    @GetMapping
    @Description("Get all students")
    @Override
    public ResponseEntity<ApiResponse<List<Student>>> getAllStudent(Integer page, Integer size) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResponse<Optional<Student>>> addStudent(StudentRequest studentRequest) {
        return null;
    }
}
