package sr._5_nut_youlong_sr_spring_homework002.utils;

import lombok.Builder;
import org.springframework.http.HttpStatus;
import sr._5_nut_youlong_sr_spring_homework002.models.response.ApiResponse;

import java.time.Instant;


@Builder

public class ResponseUtil {


    public static <T>ApiResponse<T> success(String message, T payload){

        ApiResponse<T> response = ApiResponse.<T>builder().success(true).message(message).status(HttpStatus.OK).payload(payload).timestamp(Instant.now()).build();
        return response;
    }


    public static <T>ApiResponse<T> successNoPayload(String message){

        ApiResponse<T> response = ApiResponse.<T>builder().success(true).message(message).status(HttpStatus.OK).timestamp(Instant.now()).build();
        return response;
    }


    public static <T>ApiResponse<T> fail(String message){
        ApiResponse<T> response = ApiResponse.<T>builder().success(false).message(message).status(HttpStatus.BAD_REQUEST).timestamp(Instant.now()).build();
        return response;
    }



}
