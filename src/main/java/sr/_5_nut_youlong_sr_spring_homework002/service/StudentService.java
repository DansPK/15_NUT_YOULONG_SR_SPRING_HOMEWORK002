package sr._5_nut_youlong_sr_spring_homework002.service;

import org.springframework.http.ResponseEntity;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Course;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Student;
import sr._5_nut_youlong_sr_spring_homework002.models.request.CourseRequest;
import sr._5_nut_youlong_sr_spring_homework002.models.request.StudentRequest;
import sr._5_nut_youlong_sr_spring_homework002.models.response.ApiResponse;

import java.util.List;
import java.util.Optional;

public interface StudentService {
    List<Student> getAllStudent(Integer page, Integer size);


    Optional<Student> getStudentById(Integer id);

    Student addStudent(StudentRequest studentRequest);

    Optional<Student> updateStudentId(Integer id, StudentRequest studentRequest);

    Boolean deleteStudentById(Integer id);
}
