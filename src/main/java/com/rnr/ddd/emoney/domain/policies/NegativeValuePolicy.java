package com.rnr.ddd.emoney.domain.policies;

import java.math.BigDecimal;
import com.rnr.ddd.emoney.error.SubstractionNotAllowed;

public enum NegativeValuePolicy {
    ALLOW_NEGATIVE {
        @Override
        public void validate(BigDecimal quantity) {
            // No validation needed, negative values are allowed
        }
    },
    FORBID_NEGATIVE {
        @Override
        public void validate(BigDecimal quantity) {
            if (quantity.compareTo(BigDecimal.ZERO) < 0) {
                throw new SubstractionNotAllowed("Resulting amount cannot be negative", quantity);
            }
        }
    };

    public abstract void validate(BigDecimal resultMoney);
}
