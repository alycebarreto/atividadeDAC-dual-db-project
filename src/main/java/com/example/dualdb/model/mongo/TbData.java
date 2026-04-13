package com.example.dualdb.model.mongo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "TbData")
public class TbData {

    @Id
    private String id;

    @Field("code")
    private String code;

    @Field("text")
    private String text;

    @Field("confirmed")
    private Boolean confirmed;
}
