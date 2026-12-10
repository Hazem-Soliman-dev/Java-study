package com.pipeline.billing;

public class MinimumFeeStrategy implements FeeStrategy {

    @Override
    public long calculateFee(long amountInPiastres) {
        long baseFee = Math.round(amountInPiastres * 0.05);
        if (baseFee < 500) {
            baseFee = 500;
        }
        return baseFee + Math.round(baseFee * 0.14);
    }

    @Override
    public String getFeeDescription() {
        return "MINIMUM fee with 14% VAT";
    }
}
