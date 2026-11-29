import transaction.Account;
import reports.Report;

public class MainApp
{
    public static void main(String args[])
    {
        Account a = new Account(101, 5000);

        System.out.println("----- TRANSACTIONS -----");

        a.deposit(2000);

        a.withdraw(1000);

        Report r = new Report();

        r.generateReport(a);
         System.out.println("MOHAMMED NABEEL-1WN25CS138");
    }
}
