package sr._5_nut_youlong_sr_spring_homework002.controller.Impl;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sr._5_nut_youlong_sr_spring_homework002.controller.StudentController;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Student;
import sr._5_nut_youlong_sr_spring_homework002.models.request.StudentRequest;
import sr._5_nut_youlong_sr_spring_homework002.models.response.ApiResponse;
import sr._5_nut_youlong_sr_spring_homework002.repository.CourseRepository;
import sr._5_nut_youlong_sr_spring_homework002.repository.StudentRepository;
import sr._5_nut_youlong_sr_spring_homework002.service.CourseService;
import sr._5_nut_youlong_sr_spring_homework002.service.StudentService;
import sr._5_nut_youlong_sr_spring_homework002.utils.ResponseUtil;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentControllerImpl implements StudentController {

    private final StudentService studentService;
    private final CourseService courseService;


    @GetMapping("/{studentId}")
    @Operation(summary = "Get student by ID")
    @Override
    public ResponseEntity<ApiResponse<Optional<Student>>> getStudentById(@PathVariable("studentId") Integer id) {
        Optional<Student> student = studentService.getStudentById(id);

        if (student.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseUtil.fail("Student not found with the given ID",HttpStatus.NOT_FOUND));
        }

        return ResponseEntity.status(HttpStatus.OK).
                body(ResponseUtil.success("Student fetch successfully",
                        student,HttpStatus.OK));
    }


    @PutMapping("/{studentId}")
    @Operation(summary = "Update student by ID")
    @Override
    public ResponseEntity<ApiResponse<Optional<Student>>> updateStudentById(
            @PathVariable("studentId") Integer id,
            @RequestBody StudentRequest studentRequest) {

        Optional<Student> isStuExisted = studentService.getStudentById(id);

        if (isStuExisted.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ResponseUtil.fail("Student not found with given ID", HttpStatus.NOT_FOUND));
        }

        if (checkExistedCourse(studentRequest)) return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ResponseUtil.fail("Course not found with given ID", HttpStatus.NOT_FOUND));

        return ResponseEntity.ok(ResponseUtil.success("Student Update Successfully",
                studentService.updateStudentById(id, studentRequest), HttpStatus.OK));
    }


    @DeleteMapping("/{studentId}")
    @Operation(summary = "Delete course by ID")
    @Override
    public ResponseEntity<ApiResponse<Void>> deleteStudentById(@PathVariable("studentId") Integer id) {
        Boolean isDeleted = studentService.deleteStudentById(id);

        if (isDeleted){

            return ResponseEntity.status(HttpStatus.OK).body(ResponseUtil.successNoPayload("Student Delete Successfully", HttpStatus.OK));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseUtil.fail("No Student found with the given ID",HttpStatus.NOT_FOUND));
    }

    @GetMapping
    @Operation(summary = "Get all students")
    @Override
    public ResponseEntity<ApiResponse<List<Student>>> getAllStudent(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer size) {
        return ResponseEntity.ok(ResponseUtil.success("Get All Student Successfully", studentService.getAllStudent(page, size), HttpStatus.OK));
    }


    @PostMapping
    @Operation(summary = "Create a new student")
    @Override
    public ResponseEntity<ApiResponse<Student>> addStudent(@RequestBody StudentRequest studentRequest) {

        if (checkExistedCourse(studentRequest)) return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ResponseUtil.fail("Course not found with given ID", HttpStatus.NOT_FOUND));
        return ResponseEntity.ok(ResponseUtil.success("Student Update Successfully", studentService.addStudent(studentRequest), HttpStatus.OK));
    }

    private boolean checkExistedCourse(StudentRequest studentRequest) {
        if (studentRequest.getCourseId() != null) {
            for (Integer courseId : studentRequest.getCourseId()) {
                if (!courseService.existsCourseById(courseId)) {
                    return true;
                }
            }
        }
        return false;
    }
}
