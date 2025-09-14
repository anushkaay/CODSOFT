package TASK2;

import java.util.*;
public class StudentGradeCalculator {
	
	static private int sum(int subjects[],int n)
	{
		int s=0;
		for(int i=0;i<n;i++)
		{
			s+= subjects[i];
		}
		return s;
	}
	
	static private double average(int s , int n)
	{
		return ((double)s/n);
	}
	
	static private void gradecalculator(double avg)
	{
		if(avg>=90)
		{
			System.out.println("Grade A+");
		}
		else if(avg>=80 && avg < 90)
		{
			System.out.println("Grade A");
		}
		else if(avg>=70 && avg < 80)
		{
			System.out.println("Grade B");
		}
		else if(avg>=60 && avg < 70)
		{
			System.out.println("Grade C");
		}
		else if(avg>=50 && avg < 60)
		{
			System.out.println("Grade D");
		}
		else
		{
			System.out.println("Grade F");
		}
	}
	
	
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("--STUDENT GRADE CALCULATOR--");
		System.out.println("Enter the number of subjects you have in your class: ");
		int number = sc.nextInt();
		System.out.println("Provide marks of all the subjects to calculate grade accordingly:");
		int subjects[] = new int[number];
		for(int i=0;i<number;i++)
		{
			System.out.println("Enter marks of subject number "+(i+1));
			 subjects[i] = sc.nextInt();
		}
		int summation = sum(subjects,number);
		double avg = average(summation , number);
		gradecalculator(avg);
		
	}

}
