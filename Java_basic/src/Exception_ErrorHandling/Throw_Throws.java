package Exception_ErrorHandling;

import java.util.Scanner;

public class Throw_Throws {
	public static void checkage(int age) {
		if(age>18) {
			throw new ArithmeticException("Age below 18 and above");
		}
	}
	public static void main(String[] args) {
		Scanner scan =new Scanner(System.in);
		System.out.println("Enter Age");
		int age=scan.nextInt();
		try {
			checkage(age);
		}
		catch(Exception e) {
			System.out.println("Error:"+e.getMessage());
		}
		finally {
			System.out.println("Program Executed");
		}
			
		}
	}

		
