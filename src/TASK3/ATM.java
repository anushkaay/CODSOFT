package TASK3;
import java.util.*;
public class ATM {
	private BankAccount account;
	public ATM(BankAccount account)
	{
		this.account = account;
	}
	public void start()
	{
		Scanner sc = new Scanner(System.in);
		int choice;
		do {
			System.out.println("\n---- ATM Menu ----");
			System.out.println("1. Check Balance");
			System.out.println("2. Deposit Money");
			System.out.println("3. Withdraw Money");
			System.out.println("4. Exit");
			System.out.print("Enter your choice: ");
			choice = sc.nextInt();
			
			if(choice == 1)
			{
				System.out.println("Your current balance is: Rs" +account.getBalance());
			}
			else if(choice == 2)
			{
				System.out.print("Enter amount to deposit: ");
				double amount = sc.nextDouble()	;
				if(account.deposit(amount))
				{
					System.out.println("Rs" + amount+ "deposited successfully.");
				}
				else
				{
					System.out.println("Invalid deposit amount.");
				}
				
			}
			else if(choice == 3)
			{
				System.out.println("Enter amount to wirhdraw: ");
				double amount = sc.nextDouble();
				if(account.withdraw(amount))
				{
					System.out.println("Rs" +amount+ "withdrawn successfully.");
				}
				else
				{
					System.out.println("Insufficient balance or invalid amount.");
				}
			}
			else if(choice == 4)
			{
				System.out.println("Thankyou for using the ATM.");
				
			}
			else
			{
				System.out.println("Invalid choice.!");
			}

		}while(choice!=4);
		sc.close();
	}

}
