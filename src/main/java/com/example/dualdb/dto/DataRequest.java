package com.example.dualdb.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DataRequest {

    @NotBlank(message = "code is required")
    private String code;

    @NotBlank(message = "text is required")
    private String text;

    @NotNull(message = "confirmed is required")
    private Boolean confirmed;
}
