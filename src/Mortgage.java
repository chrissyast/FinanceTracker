import java.time.LocalDate;

public class Mortgage {

    private double initialPrincipal;
    private double interestRate;
    private double monthlyPayment;
    private double balance;
    private int remainingMonths;
    private double mthIntPct;
    private OverpaymentAction action;
    private RepaymentType repaymentType;

    public Mortgage(Mortgage other) {
        this.initialPrincipal = other.initialPrincipal;
        this.interestRate = other.interestRate;
        this.balance = other.balance;
        this.remainingMonths = other.remainingMonths;
        this.mthIntPct = other.interestRate/100/12;
        this.action = other.action;
        this.repaymentType = other.repaymentType;
        this.monthlyPayment = other.monthlyPayment();
    }

    public Mortgage(double initialPrincipal, double interestRate, double balance, int remainingMonths, OverpaymentAction action, RepaymentType repaymentType) {
        this.initialPrincipal = initialPrincipal;
        this.interestRate = interestRate;
        this.balance = balance;
        this.remainingMonths = remainingMonths;
        this.mthIntPct = interestRate/100/12;
        this.action = action;
        this.repaymentType = repaymentType;
        this.monthlyPayment = monthlyPayment();
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
        this.mthIntPct = interestRate/100/12;
        recalculateMonthlyPayment();
    }

    public LocalDate getDate() {
        return LocalDate.now();
    }

    public double monthlyPayment(){
        if (repaymentType == RepaymentType.INTEREST_ONLY) {
            return interestForMonth();
        }
        else {
            return (mthIntPct/(1-(Math.pow((1+mthIntPct),-remainingMonths)))*balance);
        }
    }

    public static double findInterestRateForTargetPayment(Mortgage mortgage, double target) {
        Mortgage m1 = new Mortgage(mortgage);
        double adjustmentFactor = 1;
        double interestRate = mortgage.interestRate;
        double tolerance = 0.10;
        Boolean lastWasTooHigh = null;
        int iterations = 0;
        while (true) {
            m1.setInterestRate(interestRate);
            double discrepancy = m1.monthlyPayment() - target;
            if (Math.abs(discrepancy) < tolerance) {
                break;
            }

            boolean tooHigh = (discrepancy > 0);
            if (tooHigh && interestRate < 0) {
                throw new RuntimeException("Dream on!");
            }
            if (tooHigh) {
                interestRate = interestRate - adjustmentFactor;
            }
            else {
                interestRate = interestRate + adjustmentFactor;
            }
            if (lastWasTooHigh != null) {
                if (lastWasTooHigh != tooHigh) {
                    adjustmentFactor = adjustmentFactor * 0.33;
                } else {
                    adjustmentFactor = adjustmentFactor * 1.2;
                }
            }



            lastWasTooHigh = tooHigh;
            iterations++;
        }
        System.out.println(iterations + " iterations");
        return interestRate;
    }

    private double interestForMonth() {
        return mthIntPct * balance;
    }

    public void simulateOverpayment(double overpayment, int months) {
        simulateOverpayment(overpayment, months, 0);
    }

    public void simulateOverpaymentToTheDeath(double overpayment) {
        Mortgage original = new Mortgage(this);
        Mortgage overpay = new Mortgage(this);
        overpay.makeOneOffPayment(overpayment);
        double origInterest = 0;
        double overpayInterest = 0;
        while (original.balance > 0) {
            origInterest = origInterest + original.interestForMonth();
            original.makeMonthlyPayment();
        }
        while (overpay.balance > 0) {
            overpayInterest = overpayInterest + overpay.interestForMonth();
            overpay.makeMonthlyPayment();
        }
        System.out.println("original");
        System.out.println(origInterest);
        System.out.println("overpay");
        System.out.println(overpayInterest);
        System.out.println(origInterest - overpayInterest);
    }

    public void simulateOverpayment(double overpayment, int months, int offset) {
        Mortgage original = new Mortgage(this);
        Mortgage overpay = new Mortgage(this);
        overpay.makeOneOffPayment(overpayment);
        double origInterest = 0;
        double overpayInterest = 0;
        for (int o = 0; o < offset; o++) {
            original.makeMonthlyPayment();
            overpay.makeMonthlyPayment();
        }
        for (int i = 0; i < months; i++) {
            origInterest = origInterest + original.interestForMonth();
            original.makeMonthlyPayment();
            overpayInterest = overpayInterest + overpay.interestForMonth();
            overpay.makeMonthlyPayment();
        }
        System.out.println("original");
        System.out.println(origInterest);
        System.out.println("overpay");
        System.out.println(overpayInterest);
        System.out.println(origInterest - overpayInterest);
    }

    public void recalculateMonthsRegularOverpayment(double overpayment){
        LocalDate futureDate = getDate().plusMonths(monthsRemaining(overpayment));
        System.out.println("You will finish the mortgage on " + futureDate + ", " + monthsSaved(overpayment) + " months earlier than before");
    }

    public int monthsRemaining(){
        return monthsRemaining(0);
    }

    private int monthsRemaining(double overpayment){
        double top = Math.log(-((mthIntPct*this.balance/(this.monthlyPayment()+overpayment))-1));
        double bottom = Math.log(1+mthIntPct);
        return Double.valueOf(Math.ceil(-top/bottom)).intValue();
    }

    public int monthsSaved(double overpayment){
        return monthsRemaining() - monthsRemaining(overpayment);
            }


    public void recalculateMonths(){
        this.remainingMonths = monthsRemaining();
    }

    public double totalToPayOverLifetime() {
        return this.monthlyPayment * this.remainingMonths;
    }

    public void makeOneOffPayment(double payment) {
        this.balance -= payment;
        recalculate();
    }

    public void recalculate() {
        if (this.action == OverpaymentAction.REDUCE_PAYMENT) {
            recalculateMonthlyPayment();
        } else {
            recalculateMonths();
        }
    }


    public void makeMonthlyPayment(){
        makeMonthlyPayment(0);
    }

    public void makeMonthlyPayment(double overpayment) {
        double totalPayment = monthlyPayment + overpayment;
        if (balance > totalPayment) {
            balance = balance - totalPayment;
            remainingMonths--;
        }
        else balance = 0;

        if (balance == 0) {
            remainingMonths = 0;
            return;
        }

        if (overpayment > 0) {
            recalculate();
        }

    }

    public void makeMonthlyPayment(double overpayment, OverpaymentAction action) {
        this.action = action;
        makeMonthlyPayment(overpayment);
    }

    public void recalculateMonthlyPayment() {
        this.monthlyPayment = monthlyPayment();
    }

}
