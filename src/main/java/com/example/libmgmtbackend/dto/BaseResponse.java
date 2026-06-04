package com.example.libmgmtbackend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BaseResponse<T> {
    private T data;
    private String message;

    public BaseResponse() {
    }

    public BaseResponse(T data, String message) {
        this.data = data;
        this.message = message;
    }
}
