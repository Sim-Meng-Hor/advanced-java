package OOP.Inheritance;

public class Main {
    public static void main(String[] args) {
        SavingAccount savingAccount = new SavingAccount();
        savingAccount.showBalance();
        savingAccount.deposit(50);
        savingAccount.showBalance();
        savingAccount.withdraw(20);
        savingAccount.showBalance();

        //credit
        CreditCardAccount creditCardAccount = new CreditCardAccount();
    }
}
