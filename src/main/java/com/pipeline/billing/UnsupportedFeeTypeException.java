package com.pipeline.billing;

public class UnsupportedFeeTypeException extends RuntimeException {

    public UnsupportedFeeTypeException(String feeType) {
        super("Unsupported fee type: " + String.valueOf(feeType));
    }
}