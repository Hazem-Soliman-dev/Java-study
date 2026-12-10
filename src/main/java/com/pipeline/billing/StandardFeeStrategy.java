package com.pipeline.billing;

public class StandardFeeStrategy implements FeeStrategy {

    @Override
    public long calculateFee(long amountInPiastres) {
        return Math.round(amountInPiastres * 0.14);
    }

    @Override
    public String getFeeDescription() {
        return "STANDARD 14% VAT fee";
    }
}
