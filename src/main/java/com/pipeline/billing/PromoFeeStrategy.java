package com.pipeline.billing;

public class PromoFeeStrategy implements FeeStrategy {

    @Override
    public long calculateFee(long amountInPiastres) {
        long discountedAmount = amountInPiastres - 1000;
        if (discountedAmount < 0) {
            discountedAmount = 0;
        }
        return Math.round(discountedAmount * 0.10);
    }

    @Override
    public String getFeeDescription() {
        return "PROMO fee";
    }
}
