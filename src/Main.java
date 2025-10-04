

import deduction.DeductionsHelper;
import time.Period;

import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {


    public static void main(String[] args) {
        Mortgage m1 = new Mortgage(117000, 5.49, 112545.65, (35*12)+9, OverpaymentAction.REDUCE_TERM, RepaymentType.CAPITAL);
        Mortgage m2 = new Mortgage(117000, 4.09, 112545.65, (35*12)+9, OverpaymentAction.REDUCE_TERM, RepaymentType.CAPITAL);
        //System.out.println(Mortgage.findInterestRateForTargetPayment(m1, 450));
        System.out.println(m1.monthlyPayment());
        System.out.println(m2.monthlyPayment());
        //Income income = new Income(42000, DeductionsHelper.FY2024_5Deductions(), Period.PeriodType.YEAR);
        //System.out.println(income.totalAfterDeductions(Period.PeriodType.MONTH));
        //Income income2 = new Income(42000 * 0.8, DeductionsHelper.FY2024_5Deductions(), Period.PeriodType.YEAR);
        //System.out.println(income2.totalAfterDeductions(Period.PeriodType.MONTH));
        //System.out.println(income2.totalAfterDeductions(Period.PeriodType.MONTH) / income.totalAfterDeductions(Period.PeriodType.MONTH));




}

}
