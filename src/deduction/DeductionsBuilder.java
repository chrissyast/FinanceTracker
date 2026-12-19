package deduction;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DeductionsBuilder {

    private Set<Deduction> deductions;

    public DeductionsBuilder() {
        this.deductions = new HashSet<>();
    }

    public DeductionsBuilder FY2024_5Deductions() {
        deductions.addAll(Arrays.asList(new FY2024_5DIncomeTax(), new FY2024_5DStudentLoan(), new FY2024_5DNationalInsurance()));
        return this;
    }
    public DeductionsBuilder pension(double percentage) {
        deductions.add(new Pension(percentage));
        return this;
    }

    public Set<Deduction> build() {
        return this.deductions;
    }
}
