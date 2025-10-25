package com.example.info.flipkartApplication.controller;

import com.example.info.flipkartApplication.config.FlipKartResponseStatus;
import com.example.info.flipkartApplication.model.FlipKartDto;
import com.example.info.flipkartApplication.service.FlipKartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class FlipKartController {

    private final FlipKartService flipKartService;


    @GetMapping(value = "/greet")
    public ResponseEntity<?> greet(@RequestParam("msg") String msg) throws Exception {
        FlipKartResponseStatus flipKartResponseStatus = flipKartService.getGreetMsg(msg);
        return new ResponseEntity<>(flipKartResponseStatus, HttpStatusCode.valueOf(flipKartResponseStatus.getFlipKartResponseCode()));
    }

    @PostMapping(value = "/saveData")
    public ResponseEntity<?> saveData(@RequestBody FlipKartDto flipKartDto, BindingResult bindingResult) {
        FlipKartResponseStatus flipKartResponseStatus = flipKartService.saveData(flipKartDto, bindingResult);
        return new ResponseEntity<>(flipKartResponseStatus, HttpStatusCode.valueOf(flipKartResponseStatus.getFlipKartResponseCode()));
    }

    @GetMapping(value = "/byId/{id}")
    public ResponseEntity<?> fetchBasedOnId(@PathVariable("id") Integer id) {
        FlipKartResponseStatus dataBasedOnId = flipKartService.getDataBasedOnId(id);
        return new ResponseEntity<>(dataBasedOnId, HttpStatusCode.valueOf(dataBasedOnId.getFlipKartResponseCode()));
    }

    @GetMapping(value = "address")
    public ResponseEntity<?> fetchBasedOnAddress(@RequestParam("address") String address) {
        FlipKartResponseStatus dataBasedOnAddress = flipKartService.getDataBasedOnAddress(address);
        return new ResponseEntity<>(dataBasedOnAddress, HttpStatusCode.valueOf(dataBasedOnAddress.getFlipKartResponseCode()));
    }

    @GetMapping(value = "/productName")
    public ResponseEntity<?> fetchBasedOnName(@RequestParam("productName") String productName) {

        FlipKartResponseStatus dataBasedOnProductName = flipKartService.getDataBasedOnProductName(productName);

        return new ResponseEntity<>(dataBasedOnProductName, HttpStatusCode.valueOf(dataBasedOnProductName.getFlipKartResponseCode()));
    }

    @GetMapping(value = "/fetchAll")
    public ResponseEntity<?> fetchAllProducts() {
        FlipKartResponseStatus flipKartResponseStatus = flipKartService.getAllData();
        return new ResponseEntity<>(flipKartResponseStatus, HttpStatusCode.valueOf(flipKartResponseStatus.getFlipKartResponseCode()));
    }

    @PostMapping(value = "/bulkObjectSaved")
    public ResponseEntity<?> bulkObjectSaved(@RequestBody List<FlipKartDto> flipKartDtoList, BindingResult bindingResult) {
        FlipKartResponseStatus flipKartResponseStatus = flipKartService.saveBulkObjet(flipKartDtoList, bindingResult);
        return new ResponseEntity<>(flipKartResponseStatus, HttpStatusCode.valueOf(flipKartResponseStatus.getFlipKartResponseCode()));
    }
}
