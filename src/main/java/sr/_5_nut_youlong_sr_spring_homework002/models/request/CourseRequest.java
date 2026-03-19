package sr._5_nut_youlong_sr_spring_homework002.models.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CourseRequest {

private String courseName;
private String description;
private Integer instructorId;


}
