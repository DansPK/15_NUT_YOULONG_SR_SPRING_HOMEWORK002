package sr._5_nut_youlong_sr_spring_homework002.service.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Instructor;
import sr._5_nut_youlong_sr_spring_homework002.models.request.InstructorRequest;
import sr._5_nut_youlong_sr_spring_homework002.models.response.ApiResponse;
import sr._5_nut_youlong_sr_spring_homework002.repository.InstructorRepository;
import sr._5_nut_youlong_sr_spring_homework002.service.InstructorService;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class InstructorServiceImpl implements InstructorService {

    private final InstructorRepository instructorRepository;

    @Override
    public List<Instructor> getAllInstructor(Integer page, Integer size) {
        Integer offset = (page - 1) * size;
        return instructorRepository.getAllInstructor(offset, size);
    }

    @Override
    public Optional<Instructor> getInstructorById(Integer id) {

        Optional<Instructor> instructor = instructorRepository.getInstructorById(id);

        if (instructor.isEmpty()) {
            return Optional.empty();
        }

        return instructor;
    }

    @Override
    public Instructor addInstructor(InstructorRequest instructorRequest) {
        return instructorRepository.addInstructor(instructorRequest);
    }

    @Override
    public Optional<Instructor> updateInstructorById(Integer id, InstructorRequest instructorRequest) {

        Optional<Instructor> instructor = instructorRepository.updateInstructorById(id, instructorRequest);

        if (instructor.isEmpty()) {
            return Optional.empty();
        }
        return instructor;
    }


    @Override
    public Boolean deleteInstructorById(Integer id) {

        return instructorRepository.deleteInstructorById(id);
    }

}


