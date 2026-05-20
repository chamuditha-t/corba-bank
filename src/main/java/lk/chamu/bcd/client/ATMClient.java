package lk.chamu.bcd.client;

import BankingApp.Account;
import BankingApp.AccountHelper;
import org.omg.CORBA.ORB;
import org.omg.CORBA.ORBPackage.InvalidName;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;

import java.util.Scanner;

public class ATMClient {
    public static void main(String[] args) {
        ORB orb = ORB.init(args, null);
        try {
            org.omg.CORBA.Object objRef =orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            Account account = AccountHelper.narrow(ncRef.resolve_str("Bank"));

            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter your Account ID:");
            String accountId = scanner.nextLine();

            boolean running = true;

            while (running){
                System.out.println("1.Check Balance | 2.Deposit | 3.Withdrawal | 4.Exit");
                int choice = scanner.nextInt();

                switch (choice){
                    case 1:
                        System.out.println("Current Balance: "+account.getBalance(accountId));
                        break;
                    case 2:
                        System.out.println("Enter Amount to Deposit");
                        double amount = scanner.nextDouble();
                        account.deposit(accountId,amount);
                        System.out.println("Deposited successfully");
                        System.out.println("Current Balance: "+account.getBalance(accountId));
                        break;
                    case 3:
                        System.out.println("Enter Amount to Withdrawal");
                        double amountWithdraw = scanner.nextDouble();
                        account.withdraw(accountId,amountWithdraw);
                        System.out.println("Withdrawal successfully");
                        System.out.println("Current Balance: "+account.getBalance(accountId));
                        break;
                    case 4:
                        System.out.println("Exit");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice");
                }
            }

            scanner.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
