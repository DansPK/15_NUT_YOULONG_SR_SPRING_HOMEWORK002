package sr._5_nut_youlong_sr_spring_homework002.repository;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.Mapping;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Student;
import sr._5_nut_youlong_sr_spring_homework002.models.response.ApiResponse;

import java.util.List;
import java.util.Optional;

@Mapper
public interface StudentRepository {
    @Results(id = "StudentMapper", value = {
            @Result(property = "studentId", column = "student_id")
    })
    @Select("""
        SELECT * FROM students LIMIT #{size} OFFSET #{offset};
    """)

    List<Student> getAllStudent(Integer offset, Integer size);
}
