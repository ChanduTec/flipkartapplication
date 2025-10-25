package com.example.info.flipkartApplication.exception;

import com.example.info.flipkartApplication.config.FlipKartResponseStatus;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.NoHandlerFoundException;

@ControllerAdvice
public class FlipKartGlobalException {

    public FlipKartResponseStatus processExceptionHandler(Integer responseCode, String responseMessage, String responseStatus, String responseErrors) {

        return FlipKartResponseStatus.builder().flipKartResponseCode(responseCode).flipkartResponseMessage(responseMessage)
                .flipKartResponseStatus(responseStatus)
                .flipKartResponseErrors(responseErrors).build();
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> exceptionClass(Exception exception) {
        FlipKartResponseStatus exceptionClassStatus = FlipKartResponseStatus.builder().flipKartResponseCode(HttpStatus.BAD_REQUEST.value()).flipkartResponseMessage(exception.getMessage())
                .flipKartResponseStatus("Unable to process this request")
                .flipKartResponseErrors(exception.toString()).build();

        return new ResponseEntity<>(exceptionClassStatus, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<?> methodNotFound(Exception exception) {
        FlipKartResponseStatus methodNotFoundStatus = FlipKartResponseStatus.builder().flipKartResponseCode(HttpStatus.NOT_FOUND.value()).flipkartResponseMessage(exception.getMessage())
                .flipKartResponseStatus("Please check the Path")
                .flipKartResponseErrors(exception.toString()).build();
        return new ResponseEntity<>(methodNotFoundStatus, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(FlipKartEntityNotSaved.class)
    public ResponseEntity<?> entityNotAbleToSave(FlipKartEntityNotSaved flipKartEntityNotSaved) {
        FlipKartResponseStatus flipKartResponseStatus = processExceptionHandler(HttpStatus.BAD_REQUEST.value(), flipKartEntityNotSaved.getMessage(), flipKartEntityNotSaved.getLocalizedMessage(), "Please give the valid data and check the Conditions");
        return new ResponseEntity<>(flipKartResponseStatus, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(FlipKartIdNotGenerated.class)
    public ResponseEntity<?> handleFlipKartIdIssue(FlipKartIdNotGenerated flipKartIdNotGenerated) {
        FlipKartResponseStatus flipKartResponseStatus = processExceptionHandler(HttpStatus.NO_CONTENT.value(), flipKartIdNotGenerated.getMessage(), flipKartIdNotGenerated.getLocalizedMessage(), "Unable to fetch the data based on this id");

        return new ResponseEntity<>(flipKartResponseStatus, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(FlipKartAddressNotAvailable.class)
    public ResponseEntity<?> handlesAddressIssue(FlipKartAddressNotAvailable flipKartAddressNotAvailable) {
        FlipKartResponseStatus flipKartResponseStatus = processExceptionHandler(HttpStatus.NO_CONTENT.value(), flipKartAddressNotAvailable.getMessage(), flipKartAddressNotAvailable.toString(), "Unable to load the data based on this Id");
        return new ResponseEntity<>(flipKartResponseStatus, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(FlipkartProductNameNOtAvailable.class)
    public ResponseEntity<?> handleProductNameIssue(FlipkartProductNameNOtAvailable flipkartProductNameNOtAvailable) {

        FlipKartResponseStatus flipKartResponseStatus = processExceptionHandler(HttpStatus.NO_CONTENT.value(), flipkartProductNameNOtAvailable.toString(), flipkartProductNameNOtAvailable.getLocalizedMessage(), "Unable to fetch the data based on the DataBase");
        return new ResponseEntity<>(flipKartResponseStatus, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(BulkObjectSaveIssue.class)
    public ResponseEntity<?> bulkObjectIssue(BulkObjectSaveIssue bulkObjectSaveIssue) {
        FlipKartResponseStatus flipKartResponseStatus = processExceptionHandler(HttpStatus.BAD_REQUEST.value(), bulkObjectSaveIssue.getMessage(), bulkObjectSaveIssue.getLocalizedMessage(), "Please give the valid data and check the Conditions");
        return new ResponseEntity<>(flipKartResponseStatus, HttpStatus.BAD_REQUEST);
    }
}