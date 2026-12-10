package com.pipeline.billing;

public interface FeeStrategy {

    long calculateFee(long amountInPiastres);

    String supportedType();

    String getFeeDescription();
}