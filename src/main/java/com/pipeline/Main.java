package com.pipeline;

import com.pipeline.billing.BillingFeeProcessor;

public class Main {
    public static void main(String[] args) {
        BillingFeeProcessor processor = new BillingFeeProcessor();

        long standardFee = processor.processFee(20000, "STANDARD");
        long minimumFee = processor.processFee(3000, "MINIMUM");
        long promoFee = processor.processFee(5000, "PROMO");
        long invalidFee = processor.processFee(-500, "STANDARD");

        System.out.println("Standard Fee: " + standardFee);
        System.out.println("Minimum Fee: " + minimumFee);
        System.out.println("Promo Fee: " + promoFee);
        System.out.println("Invalid Fee Result: " + invalidFee);
        System.out.println("Global Total Collected Fees: " + BillingFeeProcessor.totalCollectedFees);
    }
}
