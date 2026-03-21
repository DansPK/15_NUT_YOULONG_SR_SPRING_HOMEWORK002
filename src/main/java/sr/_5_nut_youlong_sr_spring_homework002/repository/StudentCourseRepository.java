package sr._5_nut_youlong_sr_spring_homework002.repository;

import org.apache.ibatis.annotations.*;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Course;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Instructor;

import java.util.List;

@Mapper
public interface StudentCourseRepository {

    @Insert("INSERT INTO student_course (student_id, course_id) VALUES (#{studentId}, #{courseId})")
    void addStudentToCourse(Integer studentId, Integer courseId);

    @Delete("DELETE FROM student_course WHERE student_id = #{studentId} AND course_id = #{courseId}")
    void removeStudentFromCourse(Integer studentId, Integer courseId);

    @Select("SELECT COUNT(*) > 0 FROM student_course WHERE student_id = #{studentId} AND course_id = #{courseId}")
    boolean isAdded(Integer studentId, Integer courseId);

    @Results(id = "CourseByStudentMapper", value = {
            @Result(property = "courseId", column = "course_id"),
            @Result(property = "courseName", column = "course_name"),
            @Result(property = "description", column = "description"),
            @Result(property = "instructor", column = "instructor_id",
                    one = @One(select = "sr._5_nut_youlong_sr_spring_homework002.repository.InstructorRepository.getInstructorById"))
    })
    @Select("""
        SELECT c.course_id, c.course_name, c.description, c.instructor_id
        FROM courses c
        JOIN student_course sc ON c.course_id = sc.course_id
        WHERE sc.student_id = #{studentId}
    """)
    List<Course> getCoursesByStudentId(Integer studentId);

}
