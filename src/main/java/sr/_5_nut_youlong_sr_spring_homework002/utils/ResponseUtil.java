package sr._5_nut_youlong_sr_spring_homework002.utils;

import lombok.Builder;
import org.springframework.http.HttpStatus;
import sr._5_nut_youlong_sr_spring_homework002.models.response.ApiResponse;

import java.time.Instant;
import java.util.HexFormat;


@Builder

public class ResponseUtil {


    public static <T>ApiResponse<T> success(String message, T payload, HttpStatus status){

        ApiResponse<T> response = ApiResponse.<T>builder().success(true).message(message).status(status).payload(payload).timestamp(Instant.now()).build();
        return response;
    }


    public static <T>ApiResponse<T> successNoPayload(String message, HttpStatus status){

        ApiResponse<T> response = ApiResponse.<T>builder().success(true).message(message).status(status).timestamp(Instant.now()).build();
        return response;
    }


    public static <T>ApiResponse<T> fail(String message,HttpStatus status){
        ApiResponse<T> response = ApiResponse.<T>builder().success(false).message(message).status(status).timestamp(Instant.now()).build();
        return response;
    }



}
