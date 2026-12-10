package com.pipeline.billing;

import java.util.Locale;
import java.util.Map;
import java.util.Optional;

public final class FeeCalculatorFactory {

    private static final Map<String, FeeStrategy> STRATEGIES = Map.of(
            "STANDARD", new StandardFeeStrategy(),
            "MINIMUM", new MinimumFeeStrategy(),
            "PROMO", new PromoFeeStrategy()
    );

    private FeeCalculatorFactory() {
    }

    public static Optional<FeeStrategy> create(String feeType) {
        if (feeType == null || feeType.isBlank()) {
            return Optional.empty();
        }
        return Optional.ofNullable(STRATEGIES.get(feeType.trim().toUpperCase(Locale.ROOT)));
    }
}
