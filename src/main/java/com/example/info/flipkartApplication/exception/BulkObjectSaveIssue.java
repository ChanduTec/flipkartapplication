package com.example.info.flipkartApplication.exception;

public class BulkObjectSaveIssue extends RuntimeException {

    public BulkObjectSaveIssue() {
        super();
    }

    public BulkObjectSaveIssue(String message) {
        super(message);
    }
}
