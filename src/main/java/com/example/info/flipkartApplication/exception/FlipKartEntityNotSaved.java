package com.example.info.flipkartApplication.exception;

public class FlipKartEntityNotSaved  extends  RuntimeException{

    public FlipKartEntityNotSaved() {
        super();
    }

    public FlipKartEntityNotSaved(String message) {
        super(message);
    }

}
