package sr._5_nut_youlong_sr_spring_homework002.controller.Impl;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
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
public class InstructorController implements sr._5_nut_youlong_sr_spring_homework002.controller.InstructorController {

    private final InstructorService instructorService;


    @GetMapping("{instructorId}")
    @Operation(summary = "Get Instructor by Id")
    @Override
    public ResponseEntity<ApiResponse<Optional<Instructor>>> getInstructorById(@PathVariable("instructorId") Integer id) {


        if (instructorService.getInstructorById(id).isEmpty()){


            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseUtil.fail("Instructor not found"));
        }


        return ResponseEntity.status(HttpStatus.FOUND).body(ResponseUtil.success("Instructor fetch successfully",instructorService.getInstructorById(id)));
    }


    @PutMapping("{instructorId}")
    @Operation(summary = "Update Instructor by id")
    @Override
    public ResponseEntity<ApiResponse<Optional<Instructor>>> updateInstructorById(@PathVariable("instructorId") Integer id, @RequestBody  InstructorRequest instructorRequest) {
        if (instructorService.updateInstructorById(id,instructorRequest).isEmpty()){

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseUtil.fail("Instructor not found"));
        }
        return ResponseEntity.status(HttpStatus.FOUND).body(ResponseUtil.success("Instructor update successfully",instructorService.updateInstructorById(id, instructorRequest)));
    }


    @DeleteMapping("{instructorId}")
    @Operation(summary = "Delete by Id")
    @Override
    public ResponseEntity<ApiResponse<Void>> deleteInstructorById(@PathVariable("instructorId") Integer id) {
        return instructorService.deleteInstructorById(id);
    }


    @GetMapping
    @Operation(summary = "Get all instructors")
    @Override
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructor(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer size) {
        return ResponseEntity.ok(ResponseUtil.success("Instructor Fetch Successfully",instructorService.getAllInstructor(page,size)));
    }

    @PostMapping
    @Operation(summary = "Add instructors")
    @Override
    public ResponseEntity<ApiResponse<Instructor>> addInstructor(InstructorRequest instructorRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ResponseUtil.success("Instructor add successfully",instructorService.addInstructor(instructorRequest))) ;
    }
}
