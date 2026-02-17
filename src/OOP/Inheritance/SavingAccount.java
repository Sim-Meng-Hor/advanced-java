package OOP.Inheritance;

 class SavingAccount implements BankingAccount{
     private int amountOfCash = 0;

     @Override
     public void withdraw(int cash) {
         if (cash > amountOfCash){
             System.out.println("Your Balance is lower than amount you want to withdraw");
         }else {
             amountOfCash -= cash;
             System.out.println("Successfully Withdraw");
         }
     }

     @Override
     public void deposit(int cash) {
         amountOfCash += cash;
         System.out.println("Successfully deposit");
     }

     @Override
     public void showBalance() {
         System.out.print("=".repeat(20));
         System.out.print("Saving Balance");
         System.out.println("=".repeat(20));
         System.out.println("Balance : " + this.amountOfCash);
     }
 }
