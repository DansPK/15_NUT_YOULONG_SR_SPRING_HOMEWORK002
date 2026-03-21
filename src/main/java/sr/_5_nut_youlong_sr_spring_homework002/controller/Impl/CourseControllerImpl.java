package sr._5_nut_youlong_sr_spring_homework002.controller.Impl;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sr._5_nut_youlong_sr_spring_homework002.controller.CourseController;
import sr._5_nut_youlong_sr_spring_homework002.controller.InstructorController;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Course;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Instructor;
import sr._5_nut_youlong_sr_spring_homework002.models.request.CourseRequest;
import sr._5_nut_youlong_sr_spring_homework002.models.response.ApiResponse;
import sr._5_nut_youlong_sr_spring_homework002.service.CourseService;
import sr._5_nut_youlong_sr_spring_homework002.service.InstructorService;
import sr._5_nut_youlong_sr_spring_homework002.utils.ResponseUtil;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/v1/courses")
@RequiredArgsConstructor
public class CourseControllerImpl implements CourseController {

    private final CourseService courseService;
    private final InstructorService instructorService;


    @GetMapping("/{courseId}")
    @Operation(summary = "Get course by ID")
    @Override
    public ResponseEntity<ApiResponse<Optional<Course>>> getCourseById(@PathVariable("courseId") Integer id) {

        Optional<Course> course = courseService.getCourseById(id);

        if (course.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseUtil.fail("Course not found",HttpStatus.NOT_FOUND));
        }

        return ResponseEntity.status(HttpStatus.OK).
                body(ResponseUtil.success("Course fetch successfully",
                        course,HttpStatus.OK));
    }


    @PutMapping("/{courseId}")
    @Operation(summary = "Update course by ID")
    @Override
    public ResponseEntity<ApiResponse<Optional<Course>>> updateCourseById(@PathVariable("courseId") Integer id, @RequestBody CourseRequest courseRequest) {

        Optional<Instructor> existInstructor = instructorService.getInstructorById(courseRequest.getInstructorId());


        if (existInstructor.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseUtil.fail("Instructor not found with given ID",HttpStatus.NOT_FOUND));
        }
        Optional<Course> course = courseService.updateCourseById(id, courseRequest);
        if (course.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseUtil.fail("Course not found",HttpStatus.NOT_FOUND));
        }



        return ResponseEntity.status(HttpStatus.OK).
                body(ResponseUtil.success("Course Update successfully",
                        course,HttpStatus.OK));
    }


    @DeleteMapping("/{courseId}")
    @Operation(summary = "Delete course by ID")
    @Override
    public ResponseEntity<ApiResponse<Void>> deleteCourseById(@PathVariable("courseId") Integer id) {
        Boolean isDeleted = courseService.deleteCourseById(id);

        if (isDeleted){

            return ResponseEntity.status(HttpStatus.OK).body(ResponseUtil.successNoPayload("Course Delete Successfully", HttpStatus.OK));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseUtil.fail("No Course found with the given ID",HttpStatus.NOT_FOUND));
    }


    @GetMapping
    @Operation(summary = "Get all Courses")
    @Override
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourse(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer size) {
        return ResponseEntity.ok(ResponseUtil.success("Courses Fetch Successfully",courseService.getAllCourse(page,size), HttpStatus.OK));

    }

    @PostMapping
    @Operation(summary = "Create a new Courses")
    @Override
    public ResponseEntity<ApiResponse<Course>> addCourse(@RequestBody CourseRequest courseRequest) {
        Optional<Instructor> existInstructor = instructorService.getInstructorById(courseRequest.getInstructorId());
        if (existInstructor.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseUtil.fail("Instructor not found with given ID",HttpStatus.NOT_FOUND));
        }
        return ResponseEntity.ok(ResponseUtil.success("Course Add Successfully",courseService.addCourse(courseRequest), HttpStatus.OK));

    }
}
