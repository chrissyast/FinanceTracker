package deduction;

import java.util.Arrays;
import java.util.List;

public class DeductionsHelper {
    public static List<Deduction> FY2024_5Deductions() {
        return Arrays.asList(new FY2024_5DIncomeTax(), new FY2024_5DStudentLoan(), new FY2024_5DNationalInsurance());
    }
}
