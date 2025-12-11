package com.rnr.ddd.emoney.domain.percentage;

import com.rnr.ddd.emoney.domain.Range;
import com.rnr.ddd.emoney.error.InvalidRange;

public class PercentageRange implements Range<Percentage> {

    private final Percentage min;
    private final Percentage max;

    public PercentageRange(Percentage min, Percentage max) {
        if(!isValid(min, max)){
            throw new InvalidRange("Invalid Percentage Range: min should be less than or equal to max");
        }
        this.min = min;
        this.max = max;
    }

    @Override
    public Percentage getMin() {
        return min;
    }

    @Override
    public Percentage getMax() {
        return max;
    }
}
