package taxes;

public class USNIncomeMinusExpenses extends TaxSystem {
    @Override
    public int calcTaxFor(int debit, int credit) {
        int difference = debit - credit;
        if (difference > 0) {
            return (int) Math.round(difference * 0.15);
        } else {
            return 0;
        }
    }
}
