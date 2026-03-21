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
import sr._5_nut_youlong_sr_spring_homework002.service.StudentService;
import sr._5_nut_youlong_sr_spring_homework002.utils.ResponseUtil;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentControllerImpl implements StudentController {

    private final StudentService studentService;


    @GetMapping("/{studentId}")
    @Operation(summary = "Get student By ID")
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

    @Override
    public ResponseEntity<ApiResponse<Optional<Student>>> updateStudentById(Integer id, StudentRequest studentRequest) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResponse<Void>> deleteStudentById(Integer id) {
        return null;
    }

    @GetMapping
    @Operation(summary = "Get all Student")
    @Override
    public ResponseEntity<ApiResponse<List<Student>>> getAllStudent(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer size) {
        return ResponseEntity.ok(ResponseUtil.success("Get All Student Successfully", studentService.getAllStudent(page, size), HttpStatus.OK));
    }


    @PostMapping
    @Override
    public ResponseEntity<ApiResponse<Student>> addStudent(@RequestBody StudentRequest studentRequest) {

      return ResponseEntity.ok(ResponseUtil.success("Student Update Successfully", studentService.addStudent(studentRequest), HttpStatus.OK));
    }
}
