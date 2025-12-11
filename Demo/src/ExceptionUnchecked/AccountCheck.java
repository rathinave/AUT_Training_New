package ExceptionUnchecked;

import java.util.Scanner;

public class AccountCheck {
	
	public static void ValidateAmount() throws InsufficientAccountException
	{
		double deposit;
		Scanner sc  = new Scanner(System.in);
		
		System.out.println("Eneter the Deposit Amount"); deposit = sc.nextDouble();
		if(deposit < 5000.00) {
			throw new InsufficientAccountException("Insufficient Amount to create a account...!"); 
		}
		else
		{
			System.out.println("Account Created successfully....!");
		}
	}
	public static void main(String[] args) throws InsufficientAccountException {
		// TODO Auto-generated method stub
		ValidateAmount();

	}

}
