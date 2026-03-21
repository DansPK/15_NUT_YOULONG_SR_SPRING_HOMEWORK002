package sr._5_nut_youlong_sr_spring_homework002.controller.Impl;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sr._5_nut_youlong_sr_spring_homework002.controller.InstructorController;
import sr._5_nut_youlong_sr_spring_homework002.models.entity.Instructor;
import sr._5_nut_youlong_sr_spring_homework002.models.request.InstructorRequest;
import sr._5_nut_youlong_sr_spring_homework002.models.response.ApiResponse;
import sr._5_nut_youlong_sr_spring_homework002.service.InstructorService;
import sr._5_nut_youlong_sr_spring_homework002.utils.ResponseUtil;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/v1/instructors")
@RequiredArgsConstructor
public class InstructorControllerImpl implements InstructorController {

    private final InstructorService instructorService;


    @GetMapping("/{instructorId}")
    @Operation(summary = "Get instructor by ID")
    @Override
    public ResponseEntity<ApiResponse<Optional<Instructor>>> getInstructorById(@PathVariable("instructorId") Integer id) {


        if (instructorService.getInstructorById(id).isEmpty()){


            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseUtil.fail("Instructor not found",HttpStatus.NOT_FOUND));
        }


        return ResponseEntity.status(HttpStatus.FOUND).
                body(ResponseUtil.success("Instructor fetch successfully",
                        instructorService.getInstructorById(id),HttpStatus.FOUND));
    }


    @PutMapping("/{instructorId}")
    @Operation(summary = "Update instructor by ID")
    @Override
    public ResponseEntity<ApiResponse<Optional<Instructor>>> updateInstructorById(@PathVariable("instructorId") Integer id, @RequestBody  InstructorRequest instructorRequest) {
        if (instructorService.updateInstructorById(id,instructorRequest).isEmpty()){

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseUtil.fail("Instructor not found",HttpStatus.NOT_FOUND));
        }
        return ResponseEntity.status(HttpStatus.FOUND).body(ResponseUtil.success("Instructor update successfully",instructorService.updateInstructorById(id, instructorRequest),HttpStatus.OK));
    }


    @DeleteMapping("/{instructorId}")
    @Operation(summary = "Delete instructor by ID")
    @Override
    public ResponseEntity<ApiResponse<Void>> deleteInstructorById(@PathVariable("instructorId") Integer id) {

        Boolean isDeleted = instructorService.deleteInstructorById(id);

        if (isDeleted){

            return ResponseEntity.status(HttpStatus.FOUND).body(ResponseUtil.successNoPayload("Instructor Delete Successfully", HttpStatus.OK));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseUtil.fail("No instructors found with the given ID",HttpStatus.NOT_FOUND));
    }


    @GetMapping
    @Operation(summary = "Get all instructors")
    @Override
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructor(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer size) {
        return ResponseEntity.ok(ResponseUtil.success("Instructor Fetch Successfully",instructorService.getAllInstructor(page,size),HttpStatus.OK));
    }

    @PostMapping
    @Operation(summary = "Create a new instructor")
    @Override
    public ResponseEntity<ApiResponse<Instructor>> addInstructor(InstructorRequest instructorRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ResponseUtil.success("Instructor add successfully",instructorService.addInstructor(instructorRequest),HttpStatus.OK)) ;
    }
}
