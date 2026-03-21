package sr._5_nut_youlong_sr_spring_homework002.service.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Course;
import sr._5_nut_youlong_sr_spring_homework002.models.request.CourseRequest;
import sr._5_nut_youlong_sr_spring_homework002.repository.CourseRepository;
import sr._5_nut_youlong_sr_spring_homework002.service.CourseService;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    @Override
    public List<Course> getAllCourse(Integer page, Integer size) {
        Integer offset = (page - 1) * size;
        return courseRepository.getAllCourse(offset,size);
    }

    @Override
    public Optional<Course> getCourseById(Integer id) {
        return courseRepository.getCourseById(id);
    }

    @Override
    public Course addCourse(CourseRequest courseRequest) {
        return courseRepository.addCourse(courseRequest);
    }

    @Override
    public Optional<Course> updateCourseById(Integer id, CourseRequest courseRequest) {
        return courseRepository.updateCourseById(id,courseRequest);
    }

    @Override
    public Boolean deleteCourseById(Integer id) {
        return courseRepository.deleteCourseById(id);
    }

    @Override
    public Boolean existsCourseById(Integer courseId) {
        return courseRepository.getCourseById(courseId).isPresent();
    }
}
