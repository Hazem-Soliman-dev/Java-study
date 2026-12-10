package com.pipeline.billing;

import java.util.Optional;

public class BillingFeeProcessor {

    public static long totalCollectedFees = 0;

    public long processFee(long amountInPiastres, String feeType) {
        if (amountInPiastres < 0) {
            System.err.println("[ERROR] Invalid bill amount: " + amountInPiastres);
            return -1;
        }

        if (feeType == null || feeType.isBlank()) {
            System.err.println("[ERROR] Fee type is missing, defaulting to 0");
            return 0;
        }

        Optional<FeeStrategy> strategy = FeeCalculatorFactory.create(feeType);
        if (strategy.isEmpty()) {
            System.err.println("[WARN] Unknown fee type: " + feeType);
            return 0;
        }

        FeeStrategy feeStrategy = strategy.get();
        long fee = feeStrategy.calculateFee(amountInPiastres);
        System.out.println("[BILLING] Applied " + feeStrategy.getFeeDescription() + ": " + fee + " piastres");

        totalCollectedFees += fee;
        System.out.println("[AUDIT] Total collected fees so far: " + totalCollectedFees + " piastres");

        return fee;
    }
}
