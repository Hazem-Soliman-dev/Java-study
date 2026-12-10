package com.pipeline.billing;

public class MinimumFeeStrategy implements FeeStrategy {

    private static final double BASE_FEE_RATE = 0.05;
    private static final long MINIMUM_BASE_FEE_IN_PIASTRES = 500;
    private static final double VAT_RATE = 0.14;

    @Override
    public long calculateFee(long amountInPiastres) {
        if (amountInPiastres < 0) {
            throw new IllegalArgumentException("Bill amount cannot be negative: " + amountInPiastres);
        }

        long baseFee = Math.round(amountInPiastres * BASE_FEE_RATE);
        baseFee = Math.max(baseFee, MINIMUM_BASE_FEE_IN_PIASTRES);
        return baseFee + Math.round(baseFee * VAT_RATE);
    }

    @Override
    public String supportedType() {
        return "MINIMUM";
    }

    @Override
    public String getFeeDescription() {
        return "MINIMUM fee with 14% VAT";
    }
}
