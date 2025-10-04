package deduction;

import java.util.Arrays;
import java.util.List;

public class FY2024_5DNationalInsurance extends Deduction {

    Deduction.Threshold niThreshold1 = new deduction.Deduction.Threshold(12576,8);

    public FY2024_5DNationalInsurance() {
        super();
        this.thresholds = List.of(niThreshold1);
        this.name = "National Insurance";
    }
}
