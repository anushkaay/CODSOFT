package TASK1;
import java.util.Random;
import java.util.*;
public class NUMBERGAME 
{
	
	void rounds(int totalguesses, int maxScore)
	{	
		Random rand = new Random();
		int randInt = rand.nextInt((100)+1);
		
		Scanner sc = new Scanner(System.in);
		
		int initialGuess= totalguesses;
		System.out.println("Max score of this round: "+maxScore);
//		int score=0;
		while(totalguesses>0)
		{
			
			System.out.println("Enter the number: ");
			int val = sc.nextInt();
			if(val==randInt)
			{
				System.out.println("Congratulations!");
				System.out.println("You guessed the right number");
				
				break;
			
			}
			else if(val<randInt)
			{
				System.out.println("Wrong guess!");
				System.out.println("Your guess is too low.");
				System.out.println("Guess again.");
				totalguesses--;
			}
			else 
			{
				System.out.println("Wrong guess!");
				System.out.println("Your guess is too high.");
				System.out.println("Guess again.");
				totalguesses--;
			}
		}
	    int score = (int)(((double) totalguesses / initialGuess) * maxScore);
		System.out.println("Total score of this round:-> "+score);
	}
	
	
	public static void main(String [] args)
	{
		NUMBERGAME ng = new NUMBERGAME();
//		Scanner sc = new Scanner(System.in);
		
//		System.out.println(randInt);
		System.out.println("---First Round---");
		System.out.println("You have total 5 chances to guess the number:-> ");
		ng.rounds(5,30);
		System.out.println();
		System.out.println("---Second Round---");
		System.out.println("You have total 3 chances to guess the number:-> ");
		ng.rounds(3,20);
		System.out.println();
		System.out.println("---Third Round---");
		System.out.println("You have total 2 chances to guess the number:-> ");
		ng.rounds(2,10);
	}
				
	
}


