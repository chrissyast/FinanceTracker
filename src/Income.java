import deduction.Deduction;
import time.Period;

import java.util.List;
import java.util.Set;

public class Income {
    double amount;
    Set<Deduction> deductions;
    Period.PeriodType period;

    public Income(double amount, Set<Deduction> deductions, Period.PeriodType period) {
        this.amount = amount;
        this.deductions = deductions;
        this.period = period;
    }

    public double totalAfterDeductions(Period.PeriodType period) {
        return round((amount / reportPeriodDivisor(period))  - totalOfAllDeductions(period),2);
    }

    public double round(double number, int dp) {
        return (double) Math.round(number * Math.pow(10,dp)) / Math.pow(10,dp);
    }

    public void addDeduction(Deduction deduction) {
        this.deductions.add(deduction);
    }

    public double reportPeriodDivisor(Period.PeriodType reportPeriod) {
        return (Period.periodDivisor(reportPeriod) / Period.periodDivisor(this.period));
    }

    public double totalOfAllDeductions(Period.PeriodType period) {
        return totalOfAllDeductions(period, false);
    }

    public double totalOfAllDeductions(Period.PeriodType period, boolean logging) {
        double totalDeductions = 0;
        for (Deduction d : deductions) {
            double deductionAmount = d.totalDeductions(amount / reportPeriodDivisor(period), period);
            totalDeductions += deductionAmount;
            if (logging) {
                System.out.println(d.getName() + " " + deductionAmount);
            }
        }
        if (logging) {
            System.out.println("Total: " + round(totalDeductions,2));
        }
        return totalDeductions;
    }
}
