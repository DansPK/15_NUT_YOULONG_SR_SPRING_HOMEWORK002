package sr._5_nut_youlong_sr_spring_homework002.service.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Student;
import sr._5_nut_youlong_sr_spring_homework002.repository.StudentRepository;
import sr._5_nut_youlong_sr_spring_homework002.service.StudentService;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    StudentRepository studentRepository;
    @Override
    public List<Student> getAllStudent(Integer page, Integer size) {
        Integer offset = (page - 1) * size;
        return studentRepository.getAllStudent(offset, size);
    }
}
