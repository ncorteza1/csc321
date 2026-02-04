// Nathaniel Corteza
//
//
// csc 321
// lab #4
// java code

import java.util.Scanner;

public class ncorteza4 
{
	public static void main(String[] args)
	{

		System.out.println("Which pizza do you like? ");
		System.out.println(" 1. cheese pizza ");
		System.out.println(" 2. pineapple pizza");
		System.out.println(" 3. mushroom pizza");
		System.out.println(" 4. Bbq pizza");

		Scanner scanner = new Scanner(System.in);

		int userInput = scanner.nextInt();

		String pizza;

		switch (userInput)
		{
			case 1:
				pizza = "You chose cheese pizza!";
				break;
			case 2: 
				pizza = "Haha pineapple is good!";
				break;
			case 3:
				pizza = "What a good choice, you chose mushroom pizza!";
				break;
			case 4:
				pizza = "Now we are talking, you chose BBQ pizza";
				break;
			default:
				pizza = "Invalid choice.";
				break;
		}

		System.out.println(pizza);
	}
}
		
