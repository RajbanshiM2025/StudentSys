package com.example.StudentManagement.API;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ApiResponse <T> {
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty("message")
    public String message;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty("statusCode")
    public int statusCode;

     @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty("data")
    public T data;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty("listData")
    public List<T> listData;

        @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty("accessToken")
    private String accessToken;
    
     @JsonProperty("refreshToken")
    private String refreshToken;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty("role")
    private String role;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty("userId")
    private Integer userId;

}
