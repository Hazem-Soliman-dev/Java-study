package com.pipeline.billing;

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

        long fee = 0;

        if (feeType.equals("STANDARD")) {
            fee = Math.round(amountInPiastres * 0.14);
            System.out.println("[BILLING] Applied STANDARD 14% VAT fee: " + fee + " piastres");
        } else if (feeType.equals("MINIMUM")) {
            long baseFee = Math.round(amountInPiastres * 0.05);
            if (baseFee < 500) {
                baseFee = 500;
            }
            fee = baseFee + Math.round(baseFee * 0.14);
            System.out.println("[BILLING] Applied MINIMUM fee with 14% VAT: " + fee + " piastres");
        } else if (feeType.equals("PROMO")) {
            long discountedAmount = amountInPiastres - 1000;
            if (discountedAmount < 0) {
                discountedAmount = 0;
            }
            fee = Math.round(discountedAmount * 0.10);
            System.out.println("[BILLING] Applied PROMO fee: " + fee + " piastres");
        } else {
            System.err.println("[WARN] Unknown fee type: " + feeType);
            return 0;
        }

        totalCollectedFees += fee;
        System.out.println("[AUDIT] Total collected fees so far: " + totalCollectedFees + " piastres");

        return fee;
    }
}
