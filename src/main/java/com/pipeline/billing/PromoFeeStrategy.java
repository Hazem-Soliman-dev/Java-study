package com.pipeline.billing;

public class PromoFeeStrategy implements FeeStrategy {

    private static final long PROMO_DISCOUNT_IN_PIASTRES = 1000;
    private static final long MINIMUM_DISCOUNTED_AMOUNT_IN_PIASTRES = 0;
    private static final double PROMO_FEE_RATE = 0.10;

    @Override
    public long calculateFee(long amountInPiastres) {
        if (amountInPiastres < 0) {
            throw new IllegalArgumentException("Bill amount cannot be negative: " + amountInPiastres);
        }

        long discountedAmount = amountInPiastres - PROMO_DISCOUNT_IN_PIASTRES;
        if (discountedAmount < MINIMUM_DISCOUNTED_AMOUNT_IN_PIASTRES) {
            discountedAmount = MINIMUM_DISCOUNTED_AMOUNT_IN_PIASTRES;
        }
        return Math.round(discountedAmount * PROMO_FEE_RATE);
    }

    @Override
    public String supportedType() {
        return "PROMO";
    }

    @Override
    public String getFeeDescription() {
        return "PROMO fee";
    }
}