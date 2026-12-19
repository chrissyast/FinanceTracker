package deduction;

import java.util.Arrays;

public class Pension extends Deduction {

    public Pension(double v) {
        Threshold threshold = new Threshold(0, v);
        this.thresholds = Arrays.asList(threshold);
        this.name = String.format("Pension at %s%%", v);
    }
}
