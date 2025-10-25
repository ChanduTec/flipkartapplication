package com.example.info.flipkartApplication.config;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class FlipKartResponseStatus<T> {

    private Integer flipKartResponseCode;

    private String flipkartResponseMessage;

    private String flipKartResponseStatus;

    private String flipKartResponseErrors;

    private T flipkartResponseData;

}
