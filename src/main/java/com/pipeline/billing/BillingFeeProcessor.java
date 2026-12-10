package com.pipeline.billing;

import java.util.Optional;

public class BillingFeeProcessor {

    private static final long INVALID_FEE_RESULT = -1;
    private static final long NO_FEE_RESULT = 0;

    private long totalCollectedFees;

    public long processFee(long amountInPiastres, String feeType) {
        if (amountInPiastres < 0) {
            System.err.println("[ERROR] Invalid bill amount: " + amountInPiastres);
            return INVALID_FEE_RESULT;
        }

        if (feeType == null || feeType.isBlank()) {
            System.err.println("[ERROR] Fee type is missing, defaulting to 0");
            return NO_FEE_RESULT;
        }

        Optional<FeeStrategy> strategy = FeeCalculatorFactory.create(feeType);
        if (strategy.isEmpty()) {
            System.err.println("[WARN] Unknown fee type: " + feeType);
            return NO_FEE_RESULT;
        }

        FeeStrategy feeStrategy = strategy.get();
        long fee = feeStrategy.calculateFee(amountInPiastres);
        System.out.println("[BILLING] Applied " + feeStrategy.getFeeDescription() + ": " + fee + " piastres");

        totalCollectedFees += fee;
        System.out.println("[AUDIT] Total collected fees so far: " + totalCollectedFees + " piastres");

        return fee;
    }

    public long getTotalCollectedFees() {
        return totalCollectedFees;
    }
}
