import java.util.Scanner;

public class Calculator {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Input your name:");
		String username = input.nextLine();
		
		System.out.println("Enter budget (dollars, integer);");
		int budget = input.nextInt();
		
		System.out.println("Enter the price of coffee (dollars, integer):");
		int coffeeprice = input.nextInt();
		
		int cups = budget / coffeeprice;
		int change = budget % coffeeprice;
		
		System.out.println("Enter the price of the snack (dollars, integer):");
		int snackprice = input.nextInt();
		
		int snacks = change / snackprice;
		int left = change % snackprice;
		
		final String CURRENCY = "dollars";
		
		int totalspent = (cups * coffeeprice) + (snacks * snackprice);
		
		System.out.println();
		System.out.println("====== SUMMARY OF THE DAY ======");
		System.out.println("Name: " + username);
		System.out.println("Koffee: " + cups + " things");
		System.out.println("Snack: " + snacks + " things");
		System.out.println("Time wasted: " + totalspent + " " + CURRENCY);
		System.out.println("The rest of the money: " + left + " " + CURRENCY);
		System.out.println("======================");
		System.out.println();
		System.out.println("Thank you, " + username + "! Have a good day!");
		
		input.close();
	}
}
