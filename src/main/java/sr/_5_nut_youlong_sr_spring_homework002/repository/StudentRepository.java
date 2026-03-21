package sr._5_nut_youlong_sr_spring_homework002.repository;

import org.apache.ibatis.annotations.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.Mapping;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Student;
import sr._5_nut_youlong_sr_spring_homework002.models.request.StudentRequest;
import sr._5_nut_youlong_sr_spring_homework002.models.response.ApiResponse;

import java.util.List;
import java.util.Optional;

@Mapper
public interface StudentRepository {
    @Results(id = "StudentMapper", value = {
            @Result(property = "studentId", column = "student_id"),
            @Result(property = "studentName", column = "student_name"),
            @Result(property = "email", column = "email"),
            @Result(property = "phoneNumber", column = "phone_number"),
            @Result(property = "courses", column = "student_id",
                    many = @Many(select = "sr._5_nut_youlong_sr_spring_homework002.repository.StudentCourseRepository.getCoursesByStudentId"))
    })
    @Select("""
        SELECT * FROM students LIMIT #{size} OFFSET #{offset};
    """)
    List<Student> getAllStudent(Integer offset, Integer size);



    @ResultMap("StudentMapper")
    @Select("""
        SELECT * FROM students WHERE student_id = #{id}
    """)
    Optional<Student> getStudentById(Integer id);


    @ResultMap("StudentMapper")
    @Select("""
    INSERT INTO students (student_name, email, phone_number)
    VALUES (#{req.studentName}, #{req.email}, #{req.phoneNumber})
    RETURNING *
    """)
    Student addStudent(@Param("req") StudentRequest studentRequest);



    @ResultMap("StudentMapper")
    @Delete("""
    DELETE FROM students WHERE student_id = #{id}
      """)
    Boolean deleteStudentById(Integer id);


    @ResultMap("StudentMapper")
    @Select("""
    UPDATE students
    SET student_name = #{req.studentName},
        email = #{req.email},
        phone_number = #{req.phoneNumber}
    WHERE student_id = #{id}
    RETURNING *
    """)
    Optional<Student> updateStudentById(Integer id, @Param("req") StudentRequest studentRequest);
}
