package sr._5_nut_youlong_sr_spring_homework002.repository;

import org.apache.ibatis.annotations.*;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Course;
import sr._5_nut_youlong_sr_spring_homework002.models.request.CourseRequest;

import java.util.List;
import java.util.Optional;

@Mapper
public interface CourseRepository {
    @Results(id = "courseResultMap", value = {
            @Result(property = "courseId", column = "course_id"),
            @Result(property = "courseName", column = "course_name"),
            @Result(property = "description", column = "description"),
            @Result(property = "instructor.instructorId", column = "instructor_id"),
            @Result(property = "instructor.instructorName", column = "instructor_name"),
            @Result(property = "instructor.email", column = "email")
    })
    @Select("""
    SELECT c.course_id, c.course_name, c.description,
           i.instructor_id, i.instructor_name, i.email
    FROM courses c
    LEFT JOIN instructors i ON c.instructor_id = i.instructor_id
    WHERE c.course_id = #{id}
    """)
    Optional<Course> getCourseById(Integer id);


    @ResultMap("courseResultMap")
    @Select("""
    SELECT *
    FROM courses c
    LEFT JOIN instructors i ON c.instructor_id = i.instructor_id
    """)
    List<Course> getAllCourse(Integer offset, Integer size);

    @ResultMap("courseResultMap")
    @Select("""
        WITH inserted_course AS (
            INSERT INTO courses (course_name, description, instructor_id)
            VALUES (#{courseRequest.courseName}, #{courseRequest.description}, #{courseRequest.instructorId})
            RETURNING *
        )
        SELECT ic.course_id, ic.course_name, ic.description,
               i.instructor_id, i.instructor_name, i.email
        FROM inserted_course ic
        JOIN instructors i ON ic.instructor_id = i.instructor_id
    """)
    Course addCourse(@Param("courseRequest") CourseRequest courseRequest);



    @ResultMap("courseResultMap")
    @Delete("""
    DELETE FROM courses WHERE course_id = #{id}
      """)
    Boolean deleteCourseById(Integer id);

    @ResultMap("courseResultMap")
    @Select("""
        WITH updated_course AS (
            UPDATE courses
            SET course_name = #{courseRequest.courseName},
                description = #{courseRequest.description},
                instructor_id = #{courseRequest.instructorId}
            WHERE course_id = #{id}
            RETURNING *
        )
        SELECT uc.course_id, uc.course_name, uc.description,
               i.instructor_id, i.instructor_name, i.email
        FROM updated_course uc
        JOIN instructors i ON uc.instructor_id = i.instructor_id
    """)
    Optional<Course> updateCourseById(Integer id, CourseRequest courseRequest);
}
