package deduction;

import java.util.Arrays;
import java.util.List;

public class FY2024_5DIncomeTax extends Deduction {

    private final Deduction.Threshold lowerLimit = new Deduction.Threshold(12570,20);
    private final Deduction.Threshold upperLimit = new Deduction.Threshold(50271, 40);
    private final Deduction.Threshold highestLimit = new Deduction.Threshold(125140, 45);

    public FY2024_5DIncomeTax() {
        super();
        this.thresholds = Arrays.asList(lowerLimit, upperLimit, highestLimit);
        this.name = "Income Tax";
    }
}
