package com.pipeline.billing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FeeCalculatorTest {

    private BillingFeeProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new BillingFeeProcessor();
    }

    @DisplayName("Applies the minimum fee to a small bill")
    @Test
    void appliesMinimumFeeToSmallBills() {
        long fee = processor.processFee(3000, "MINIMUM");

        assertEquals(570, fee);
        assertEquals(570, processor.getTotalCollectedFees());
    }

    @DisplayName("Applies the standard fee to a large bill")
    @Test
    void appliesStandardFeeToLargeBills() {
        long fee = processor.processFee(20000, "STANDARD");

        assertEquals(2800, fee);
        assertEquals(2800, processor.getTotalCollectedFees());
    }

    @DisplayName("Rejects negative bill amounts")
    @Test
    void rejectsNegativeBillAmount() {
        long fee = processor.processFee(-500, "STANDARD");

        assertEquals(-1, fee);
        assertEquals(0, processor.getTotalCollectedFees());
    }
}
