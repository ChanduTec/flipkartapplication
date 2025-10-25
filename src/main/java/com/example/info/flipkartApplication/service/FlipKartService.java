package com.example.info.flipkartApplication.service;

import com.example.info.flipkartApplication.config.FlipKartResponseStatus;
import com.example.info.flipkartApplication.model.FlipKartDto;
import org.springframework.validation.BindingResult;

import java.util.List;

public interface FlipKartService {

    FlipKartResponseStatus getGreetMsg(String msg) throws Exception;

    FlipKartResponseStatus saveData(FlipKartDto flipKartDto, BindingResult bindingResult);

    FlipKartResponseStatus getDataBasedOnId(Integer id);

    FlipKartResponseStatus getDataBasedOnAddress(String address);

    FlipKartResponseStatus getDataBasedOnProductName(String productName);

    FlipKartResponseStatus getAllData();

    FlipKartResponseStatus saveBulkObjet(List<FlipKartDto> flipKartDtoList, BindingResult bindingResult);
}
