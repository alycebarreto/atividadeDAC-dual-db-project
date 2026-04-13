package com.example.dualdb.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DataResponse {

    private Long postgresId;
    private String mongoId;
    private String code;
    private String text;
    private Boolean confirmed;
}
