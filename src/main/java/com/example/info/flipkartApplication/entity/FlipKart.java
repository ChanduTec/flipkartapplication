package com.example.info.flipkartApplication.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.antlr.v4.runtime.misc.NotNull;


@Entity
@Table
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FlipKart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Integer flipKartId;

    @NotNull
    private String flipKartProductName;

    @NotNull
    private String flipKartProductAddress;

    @jakarta.validation.constraints.NotNull
    private Boolean flipKartProductAvailability;

    @NotNull
    private Double flipKartProductCost;


    @NotNull
    private String authorizedBy;


    @NotNull
    @Min(value = 1, message = "Product age must be at least 1")
    private Integer flipKartProductAge;


}
