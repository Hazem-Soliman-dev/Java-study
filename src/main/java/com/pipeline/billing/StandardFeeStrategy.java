package com.pipeline.billing;

public class StandardFeeStrategy implements FeeStrategy {

    private static final double STANDARD_FEE_RATE = 0.14;

    @Override
    public long calculateFee(long amountInPiastres) {
        if (amountInPiastres < 0) {
            throw new IllegalArgumentException("Bill amount cannot be negative: " + amountInPiastres);
        }

        return Math.round(amountInPiastres * STANDARD_FEE_RATE);
    }

    @Override
    public String supportedType() {
        return "STANDARD";
    }

    @Override
    public String getFeeDescription() {
        return "STANDARD 14% VAT fee";
    }
}