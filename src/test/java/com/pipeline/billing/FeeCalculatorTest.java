package com.pipeline.billing;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FeeCalculatorTest {

    @DisplayName("Applies the minimum fee to a small bill")
    @ParameterizedTest
    @CsvSource({
            "0, 570",
            "3000, 570",
            "10000, 570",
            "20000, 1140",
            "1000000000000000, 57000000000000"
    })
    void appliesMinimumFeeToSmallBills(long amount, long expectedFee) {
        // Arrange
        MinimumFeeStrategy strategy = new MinimumFeeStrategy();

        // Act
        long actualFee = strategy.calculateFee(amount);

        // Assert
        assertEquals(expectedFee, actualFee);
    }

    @DisplayName("Applies the standard fee to a large bill")
    @ParameterizedTest
    @CsvSource({
            "0, 0",
            "1, 0",
            "10000, 1400",
            "20000, 2800",
            "1000000000000000, 140000000000000"
    })
    void appliesStandardFeeToLargeBills(long amount, long expectedFee) {
        // Arrange
        StandardFeeStrategy strategy = new StandardFeeStrategy();

        // Act
        long actualFee = strategy.calculateFee(amount);

        // Assert
        assertEquals(expectedFee, actualFee);
    }

    @DisplayName("Applies the promotional fee after the discount")
    @ParameterizedTest
    @CsvSource({
            "0, 0",
            "1000, 0",
            "2000, 100",
            "5000, 400",
            "1000000000000000, 99999999999900"
    })
    void appliesPromotionalFee(long amount, long expectedFee) {
        // Arrange
        PromoFeeStrategy strategy = new PromoFeeStrategy();

        // Act
        long actualFee = strategy.calculateFee(amount);

        // Assert
        assertEquals(expectedFee, actualFee);
    }

    @DisplayName("Rejects negative bill amounts in the processor")
    @ParameterizedTest
    @CsvSource({"-1", "-500"})
    void rejectsNegativeBillAmount(long amount) {
        // Arrange
        BillingFeeProcessor processor = new BillingFeeProcessor(createFactory());

        // Act / Assert
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> processor.processFee(amount, "STANDARD")),
                () -> assertEquals(0, processor.getTotalCollectedFees())
        );
    }

    @DisplayName("Rejects negative bill amounts in each fee strategy")
    @ParameterizedTest
    @CsvSource({"-1", "-500"})
    void strategiesRejectNegativeBillAmounts(long amount) {
        // Arrange
        MinimumFeeStrategy minimumStrategy = new MinimumFeeStrategy();
        StandardFeeStrategy standardStrategy = new StandardFeeStrategy();
        PromoFeeStrategy promoStrategy = new PromoFeeStrategy();

        // Act / Assert
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> minimumStrategy.calculateFee(amount)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> standardStrategy.calculateFee(amount)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> promoStrategy.calculateFee(amount))
        );
    }

    @DisplayName("Factory creates each supported fee strategy")
    @ParameterizedTest
    @CsvSource({
            "MINIMUM, MinimumFeeStrategy",
            "minimum, MinimumFeeStrategy",
            "STANDARD, StandardFeeStrategy",
            " STANDARD , StandardFeeStrategy",
            "PROMO, PromoFeeStrategy",
            "promo, PromoFeeStrategy"
    })
    void factoryCreatesSupportedStrategies(String feeType, String expectedClass) {
        // Arrange
        FeeCalculatorFactory factory = createFactory();

        // Act
        FeeStrategy strategy = factory.getStrategy(feeType);

        // Assert
        assertEquals(expectedClass, strategy.getClass().getSimpleName());
        assertFalse(strategy.getFeeDescription().isBlank());
    }

    @DisplayName("Rejects unsupported, blank, and null fee types")
    @ParameterizedTest
    @CsvSource(value = {"UNKNOWN", "''", "NULL"}, nullValues = "NULL")
    void rejectsUnsupportedFeeType(String feeType) {
        // Arrange
        FeeCalculatorFactory factory = createFactory();

        // Act
        UnsupportedFeeTypeException exception = assertThrows(
                UnsupportedFeeTypeException.class,
                () -> factory.getStrategy(feeType)
        );

        // Assert
        assertEquals("Unsupported fee type: " + String.valueOf(feeType), exception.getMessage());
    }

    @DisplayName("Processor accumulates fees from multiple strategy calls")
    @Test
    void processorAccumulatesCollectedFees() {
        // Arrange
        BillingFeeProcessor processor = new BillingFeeProcessor(createFactory());

        // Act
        long standardFee = processor.processFee(20000, "STANDARD");
        long minimumFee = processor.processFee(3000, "MINIMUM");
        long promoFee = processor.processFee(5000, "PROMO");

        // Assert
        assertAll(
                () -> assertEquals(2800, standardFee),
                () -> assertEquals(570, minimumFee),
                () -> assertEquals(400, promoFee),
                () -> assertEquals(3770, processor.getTotalCollectedFees())
        );
    }

    @DisplayName("Unknown fee types do not change the collected total")
    @ParameterizedTest
    @CsvSource(value = {"UNKNOWN", "''", "NULL"}, nullValues = "NULL")
    void unknownFeeTypesDoNotChangeCollectedTotal(String feeType) {
        // Arrange
        BillingFeeProcessor processor = new BillingFeeProcessor(createFactory());

        // Act
        long fee = processor.processFee(1000, feeType);

        // Assert
        assertEquals(0, fee);
        assertEquals(0, processor.getTotalCollectedFees());
    }

    @DisplayName("Processor handles zero bills across all strategies")
    @ParameterizedTest
    @CsvSource({
            "STANDARD, 0",
            "MINIMUM, 570",
            "PROMO, 0"
    })
    void zeroBillsAreHandledByEveryStrategy(String feeType, long expectedFee) {
        // Arrange
        BillingFeeProcessor processor = new BillingFeeProcessor(createFactory());

        // Act
        long actualFee = processor.processFee(0, feeType);

        // Assert
        assertEquals(expectedFee, actualFee);
    }

    private FeeCalculatorFactory createFactory() {
        return new FeeCalculatorFactory(List.of(
                new MinimumFeeStrategy(),
                new StandardFeeStrategy(),
                new PromoFeeStrategy()
        ));
    }
}