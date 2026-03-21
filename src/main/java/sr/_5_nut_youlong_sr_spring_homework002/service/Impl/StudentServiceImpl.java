package sr._5_nut_youlong_sr_spring_homework002.service.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Course;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Student;
import sr._5_nut_youlong_sr_spring_homework002.models.request.StudentRequest;
import sr._5_nut_youlong_sr_spring_homework002.repository.CourseRepository;
import sr._5_nut_youlong_sr_spring_homework002.repository.StudentCourseRepository;
import sr._5_nut_youlong_sr_spring_homework002.repository.StudentRepository;
import sr._5_nut_youlong_sr_spring_homework002.service.StudentService;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentCourseRepository studentCourseRepository;
    private final CourseRepository courseRepository;

    @Override
    public List<Student> getAllStudent(Integer page, Integer size) {
        Integer offset = (page - 1) * size;
        return studentRepository.getAllStudent(offset, size);
    }

    @Override
    public Optional<Student> getStudentById(Integer id) {
            Optional<Student> student = studentRepository.getStudentById(id);

            if (student.isPresent()) {
                List<Course> courses = studentCourseRepository.getCoursesByStudentId(id);
                student.get().setCourses(courses);
            }

            return student;
    }

    @Override
    public Student addStudent(StudentRequest studentRequest) {
        Integer stuId = studentRepository.addStudent(studentRequest).getStudentId();


        for (Integer courseId : studentRequest.getCourseId()) {
            studentCourseRepository.addStudentToCourse(stuId, courseId);
        }

        Student student = studentRepository.getStudentById(stuId).get();

        return student;

    }

    @Override
    public Optional<Student> updateStudentById(Integer id, StudentRequest studentRequest) {
        Integer stuId = studentRepository.updateStudentById(id, studentRequest).get().getStudentId();

        studentCourseRepository.deleteByStudentId(stuId);

        if (studentRequest.getCourseId() != null) {
            for (Integer courseId : studentRequest.getCourseId()) {
                studentCourseRepository.addStudentToCourse(stuId, courseId);
            }
        }

        Optional<Student> student = studentRepository.getStudentById(stuId);
        if (student.isPresent()) {
            List<Course> courses = studentCourseRepository.getCoursesByStudentId(stuId);
            student.get().setCourses(courses);
        }

        return student;
    }

    @Override
    public Boolean deleteStudentById(Integer id) {
        return studentRepository.deleteStudentById(id);
    }


}
