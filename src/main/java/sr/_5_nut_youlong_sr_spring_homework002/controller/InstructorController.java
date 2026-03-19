package sr._5_nut_youlong_sr_spring_homework002.controller;

import org.springframework.http.ResponseEntity;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Instructor;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Student;
import sr._5_nut_youlong_sr_spring_homework002.models.request.InstructorRequest;
import sr._5_nut_youlong_sr_spring_homework002.models.request.StudentRequest;
import sr._5_nut_youlong_sr_spring_homework002.models.response.ApiResponse;

import java.util.List;
import java.util.Optional;

public interface InstructorController {
    ResponseEntity<ApiResponse<Optional<Instructor>>> getInstructorById(Integer id);
    ResponseEntity<ApiResponse<Optional<Instructor>>> updateInstructorById(Integer id, InstructorRequest instructorRequest);
    ResponseEntity<ApiResponse<Void>> deleteInstructorById(Integer id);
    ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructor(Integer page, Integer size);
    ResponseEntity<ApiResponse<Instructor>> addInstructor(InstructorRequest instructorRequest);


}
