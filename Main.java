import taxes.USNIncome;
import taxes.USNIncomeMinusExpenses;

public class Main {
    public static void main(String[] args) {
        Company company1 = new Company("ИП", new USNIncome());
        Company company2 = new Company("ООО", new USNIncomeMinusExpenses());

        System.out.println("УСН доходы");
        company1.shiftMoney(1000); // Доход
        company1.shiftMoney(-300); // Расход
        company1.payTaxes();

        System.out.println("\nУСН доходы минус расходы");
        company2.shiftMoney(1000); // Доход
        company2.shiftMoney(-300); // Расход
        company2.payTaxes();

        System.out.println("\nсмена системы налогообложения");
        company1.setTaxSystem(new USNIncomeMinusExpenses());
        company1.shiftMoney(1000);
        company1.shiftMoney(-300);
        company1.payTaxes();

    }
}