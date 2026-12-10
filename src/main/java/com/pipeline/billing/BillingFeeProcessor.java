package com.pipeline.billing;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class FeeCalculatorFactory {

    private final Map<String, FeeStrategy> strategies;

    public FeeCalculatorFactory(List<FeeStrategy> strategies) {
        Objects.requireNonNull(strategies, "strategies must not be null");

        this.strategies = strategies.stream()
                .map(strategy -> Objects.requireNonNull(strategy, "strategy must not be null"))
                .collect(Collectors.toUnmodifiableMap(
                        FeeCalculatorFactory::normalizedSupportedType,
                        Function.identity()
                ));
    }

    public FeeStrategy getStrategy(String feeType) {
        if (feeType == null || feeType.isBlank()) {
            throw new UnsupportedFeeTypeException(feeType);
        }

        String normalizedFeeType = feeType.trim().toUpperCase(Locale.ROOT);
        FeeStrategy strategy = strategies.get(normalizedFeeType);

        if (strategy == null) {
            throw new UnsupportedFeeTypeException(feeType);
        }

        return strategy;
    }

    private static String normalizedSupportedType(FeeStrategy strategy) {
        String supportedType = strategy.supportedType();

        if (supportedType == null || supportedType.isBlank()) {
            throw new IllegalArgumentException(
                    "Strategy type must not be null or blank: " + strategy.getClass().getName()
            );
        }

        return supportedType.trim().toUpperCase(Locale.ROOT);
    }
}