package sr._5_nut_youlong_sr_spring_homework002.repository;

import org.apache.ibatis.annotations.*;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Instructor;
import sr._5_nut_youlong_sr_spring_homework002.models.request.InstructorRequest;

import java.util.List;
import java.util.Optional;

@Mapper
public interface InstructorRepository {

    @Results(id = "instructorMapper", value = {
            @Result(property = "instructorId", column = "instructor_id"),
            @Result(property = "instructorName", column = "instructor_name"),
            @Result(property = "email", column = "email")
    })
    @Select("""
        SELECT * FROM instructors LIMIT #{size} OFFSET #{offset};
    """)
    List<Instructor> getAllInstructor(Integer offset, Integer size);


    @ResultMap("instructorMapper")
    @Select("""
        SELECT * FROM instructors WHERE instructor_id = #{id}
    """)
    Optional<Instructor> getInstructorById(Integer id);


    @ResultMap("instructorMapper")
    @Select("""
        INSERT INTO instructors VALUES (default, #{req.instructorName}, #{req.email}) RETURNING *;
    """)
    Instructor addInstructor(@Param("req") InstructorRequest instructorRequest);


    @ResultMap("instructorMapper")
    @Select("""
             UPDATE instructors SET instructor_name = #{req.instructorName},
             email = #{req.email}
             WHERE instructor_id = #{id}
             RETURNING *
           """)
    Optional<Instructor> updateInstructorById(Integer id, @Param("req") InstructorRequest instructorRequest);

    @ResultMap("instructorMapper")
    @Delete("""
    DELETE FROM instructors WHERE instructor_id = #{id}
      """)
    Boolean deleteInstructorById(Integer id);



}

