package com.ShopSphepre.common.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T>{
    private boolean status;
    private String message;
      private T data;

    @Builder.Default
    private Instant timeStamp= Instant.now();

    public static <T> ApiResponse<T> success(String message, T data){
        return ApiResponse.<T>builder()
                .status(true)
                .message(message)
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> error(String message){
        return  ApiResponse.<T>builder()
                .status(false)
                .message(message)
                .build();
    }
}
