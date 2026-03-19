package sr._5_nut_youlong_sr_spring_homework002.service;

import org.springframework.http.ResponseEntity;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Student;
import sr._5_nut_youlong_sr_spring_homework002.models.response.ApiResponse;

import java.util.List;
import java.util.Optional;

public interface StudentService {
    List<Student> getAllStudent(Integer page, Integer size);
}
