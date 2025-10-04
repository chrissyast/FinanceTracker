package deduction;

import java.util.List;

public class FY2024_5DStudentLoan extends Deduction {

    Threshold slThreshold = new deduction.Deduction.Threshold(22015,9);

    public FY2024_5DStudentLoan() {
        super();
        this.thresholds = List.of(slThreshold);
        this.name = "Student Loan";
    }
}
