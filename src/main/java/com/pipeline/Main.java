package com.pipeline;

import com.pipeline.billing.BillingFeeProcessor;

public class Main {
    private static final long STANDARD_BILL_AMOUNT = 20000;
    private static final long MINIMUM_BILL_AMOUNT = 3000;
    private static final long PROMO_BILL_AMOUNT = 5000;
    private static final long INVALID_BILL_AMOUNT = -500;

    public static void main(String[] args) {
        BillingFeeProcessor processor = new BillingFeeProcessor();

        long standardFee = processor.processFee(STANDARD_BILL_AMOUNT, "STANDARD");
        long minimumFee = processor.processFee(MINIMUM_BILL_AMOUNT, "MINIMUM");
        long promoFee = processor.processFee(PROMO_BILL_AMOUNT, "PROMO");
        long invalidFee = processor.processFee(INVALID_BILL_AMOUNT, "STANDARD");

        System.out.println("Standard Fee: " + standardFee);
        System.out.println("Minimum Fee: " + minimumFee);
        System.out.println("Promo Fee: " + promoFee);
        System.out.println("Invalid Fee Result: " + invalidFee);
        System.out.println("Processor Total Collected Fees: " + processor.getTotalCollectedFees());
    }
}
