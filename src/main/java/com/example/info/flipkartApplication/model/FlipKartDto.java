package com.example.info.flipkartApplication.model;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FlipKartDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Integer flipKartId;

    @NotNull
    private String flipKartProductName;

    @NotNull
    private String flipKartProductAddress;



    @NotNull
    private Boolean flipKartProductAvailability;

    @NotNull
    private Double flipKartProductCost;

    @NotNull
    private String authorizedBy;


    @NotNull
    @Min(value = 1, message = "Product age must be at least 1")
    private Integer flipKartProductAge;


}
