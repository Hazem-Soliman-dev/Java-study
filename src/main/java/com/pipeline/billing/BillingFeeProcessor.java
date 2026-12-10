package com.pipeline.billing;
‎
‎import java.util.Objects;
‎
‎public class BillingFeeProcessor {
‎
‎    private static final long NO_FEE_RESULT = 0;
‎
‎    private final FeeCalculatorFactory feeCalculatorFactory;
‎    private long totalCollectedFees;
‎
‎    public BillingFeeProcessor(FeeCalculatorFactory feeCalculatorFactory) {
‎        this.feeCalculatorFactory = Objects.requireNonNull(
‎                feeCalculatorFactory,
‎                "feeCalculatorFactory must not be null"
‎        );
‎    }
‎
‎    public long processFee(long amountInPiastres, String feeType) {
‎        if (amountInPiastres < 0) {
‎            throw new IllegalArgumentException("Bill amount cannot be negative: " + amountInPiastres);
‎        }
‎
‎        if (feeType == null || feeType.isBlank()) {
‎            System.err.println("[ERROR] Fee type is missing, defaulting to 0");
‎            return NO_FEE_RESULT;
‎        }
‎
‎        FeeStrategy feeStrategy;
‎        try {
‎            feeStrategy = feeCalculatorFactory.getStrategy(feeType);
‎        } catch (UnsupportedFeeTypeException exception) {
‎            System.err.println("[WARN] Unknown fee type: " + feeType);
‎            return NO_FEE_RESULT;
‎        }
‎
‎        long fee = feeStrategy.calculateFee(amountInPiastres);
‎        System.out.println("[BILLING] Applied " + feeStrategy.getFeeDescription() + ": " + fee + " piastres");
‎
‎        totalCollectedFees += fee;
‎        System.out.println("[AUDIT] Total collected fees so far: " + totalCollectedFees + " piastres");
‎
‎        return fee;
‎    }
‎
‎    public long getTotalCollectedFees() {
‎        return totalCollectedFees;
‎    }
‎}