package sr._5_nut_youlong_sr_spring_homework002.service;

import org.springframework.http.ResponseEntity;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Instructor;
import sr._5_nut_youlong_sr_spring_homework002.models.request.InstructorRequest;
import sr._5_nut_youlong_sr_spring_homework002.models.response.ApiResponse;

import java.util.List;
import java.util.Optional;

public interface InstructorService {
    List<Instructor> getAllInstructor(Integer page, Integer size);

    Optional<Instructor> getInstructorById(Integer id);

    Instructor addInstructor(InstructorRequest instructorRequest);

    Optional<Instructor> updateInstructorById(Integer id, InstructorRequest instructorRequest);

    Boolean deleteInstructorById(Integer id);
}
