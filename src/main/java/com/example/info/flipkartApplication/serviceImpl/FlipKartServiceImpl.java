package com.example.info.flipkartApplication.serviceImpl;

import com.example.info.flipkartApplication.config.FlipKartResponseStatus;
import com.example.info.flipkartApplication.entity.FlipKart;
import com.example.info.flipkartApplication.exception.FlipKartAddressNotAvailable;
import com.example.info.flipkartApplication.exception.FlipKartEntityNotSaved;
import com.example.info.flipkartApplication.exception.FlipKartIdNotGenerated;
import com.example.info.flipkartApplication.exception.FlipkartProductNameNOtAvailable;
import com.example.info.flipkartApplication.model.FlipKartDto;
import com.example.info.flipkartApplication.repository.FlipKartRepository;
import com.example.info.flipkartApplication.service.FlipKartService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FlipKartServiceImpl implements FlipKartService {

    private final FlipKartRepository flipKartRepository;

    private final ObjectMapper objectMapper;

    @Autowired
    private Validator validator;

    @Override
    public FlipKartResponseStatus getGreetMsg(String msg) {
        if (msg.isEmpty() || msg.equals("") || msg.isBlank())
            throw new RuntimeException("Please check the url");

        // I am Giving the Wrong URL But 404 method not found is not showing
        return new FlipKartResponseStatus().builder().flipkartResponseData("Welcome to the FlipKart App" + "  " + msg).flipKartResponseCode(HttpStatus.OK.value()).build();
    }

    @Override
    public FlipKartResponseStatus saveData(FlipKartDto flipKartDto, BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            throw new FlipKartEntityNotSaved("Unable to save the Flipkart Object Because it contains some Errors on ServerSide Validation:");

        FlipKart flipKart = objectMapper.convertValue(flipKartDto, FlipKart.class);

        FlipKart flipkartSave = flipKartRepository.save(flipKart);

        FlipKartDto flipKartDtoSaved = objectMapper.convertValue(flipkartSave, FlipKartDto.class);

        return new FlipKartResponseStatus().builder().flipkartResponseData(flipKartDtoSaved).flipKartResponseCode(HttpStatus.OK.value()).build();
    }

    @Override
    public FlipKartResponseStatus getDataBasedOnId(Integer id) {
        if (id == null || id.equals(""))
            throw new RuntimeException("Please check the url");

        Optional<FlipKart> byId = flipKartRepository.findById(id);
        if (byId.isEmpty())
            throw new FlipKartIdNotGenerated("Based on this value No data was created in the application");

        FlipKart flipKart = byId.get();

        FlipKartDto flipKartDto = objectMapper.convertValue(flipKart, FlipKartDto.class);

        return FlipKartResponseStatus.builder().flipkartResponseData(flipKartDto).flipKartResponseCode(HttpStatus.OK.value()).build();
    }

    @Override
    public FlipKartResponseStatus getDataBasedOnAddress(String address) {
        if (address.isBlank() || address.isBlank())
            throw new RuntimeException("Please check the url");

        FlipKart byFlipKartProductAddress = flipKartRepository.findByFlipKartProductAddress(address);
        if (Objects.isNull(byFlipKartProductAddress))
            throw new FlipKartAddressNotAvailable("No Address is available on this--" + address);

        FlipKartDto flipKartDto = objectMapper.convertValue(byFlipKartProductAddress, FlipKartDto.class);

        return new FlipKartResponseStatus().builder().flipkartResponseData(flipKartDto).flipKartResponseCode(HttpStatus.OK.value()).build();
    }

    @Override
    public FlipKartResponseStatus getDataBasedOnProductName(String productName) {
        if (productName.isBlank() || productName.isBlank())
            throw new RuntimeException("Please check the url");

        FlipKart byFlipKartProductName = flipKartRepository.findByFlipKartProductName(productName);
        if (Objects.isNull(byFlipKartProductName))
            throw new FlipkartProductNameNOtAvailable("No Data was available on this productName");

        FlipKartDto flipKartDto = objectMapper.convertValue(byFlipKartProductName, FlipKartDto.class);

        return new FlipKartResponseStatus().builder().flipkartResponseData(flipKartDto).flipKartResponseCode(HttpStatus.OK.value()).build();
    }

    @Override
    public FlipKartResponseStatus getAllData() {
        List<FlipKart> products = flipKartRepository.findAll();

        List<FlipKartDto> productDtos = products.stream()
                .map(product -> objectMapper.convertValue(product, FlipKartDto.class))
                .collect(Collectors.toList());

        return FlipKartResponseStatus.builder()
                .flipkartResponseData(productDtos) // 👈 now it's a list, not one object
                .flipKartResponseCode(HttpStatus.OK.value())
                .flipkartResponseMessage("Products fetched successfully")
                .flipKartResponseStatus("SUCCESS")
                .build();
    }



    @Override
    public FlipKartResponseStatus saveBulkObjet(List<FlipKartDto> flipKartDtoList, BindingResult bindingResult) {
        List<FlipKartDto> successList = new ArrayList<>();
        List<String> errorList = new ArrayList<>();

        for (FlipKartDto dto : flipKartDtoList) {
            Set<ConstraintViolation<FlipKartDto>> violations = validator.validate(dto);

            if (!violations.isEmpty()) {
                String errors = violations.stream()
                        .map(ConstraintViolation::getMessage)
                        .collect(Collectors.joining(", "));
                errorList.add("Validation failed for product: " + dto.getFlipKartProductName() + " - " + errors);
                continue; // skip saving this record
            }

            try {
                FlipKart entity = objectMapper.convertValue(dto, FlipKart.class);
                entity.setFlipKartId(null);
                FlipKart saved = flipKartRepository.save(entity);
                successList.add(objectMapper.convertValue(saved, FlipKartDto.class));
            } catch (Exception ex) {
                errorList.add("Failed to save product: " + dto.getFlipKartProductName() + " - " + ex.getMessage());
            }
        }

        if (!successList.isEmpty() && errorList.isEmpty()) {
            return FlipKartResponseStatus.builder()
                    .flipKartResponseCode(201)
                    .flipkartResponseMessage("All records created successfully")
                    .flipKartResponseStatus("Created")
                    .flipkartResponseData(successList)
                    .flipKartResponseErrors(errorList.toString())
                    .build();
        }

        if (!successList.isEmpty() && !errorList.isEmpty()) {
            return FlipKartResponseStatus.builder()
                    .flipKartResponseCode(207)
                    .flipkartResponseMessage("Some records saved, some failed")
                    .flipKartResponseStatus("Multi-Status")
                    .flipkartResponseData(successList)
                    .flipKartResponseErrors(errorList.toString())
                    .build();
        }

        return FlipKartResponseStatus.builder()
                .flipKartResponseCode(400)
                .flipkartResponseMessage("All records failed to save")
                .flipKartResponseStatus("Bad Request")
                .flipKartResponseErrors(errorList.toString())
                .build();
    }
}