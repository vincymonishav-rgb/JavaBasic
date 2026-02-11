package Exception_ErrorHandling;

import java.util.Scanner;

public class Exception1 {
	public static void main(String[] args) {
		Scanner value=new Scanner(System.in);
		try {
			System.out.println("Enter the Value Number:");
			int a=value.nextInt();
		}
		catch(Exception e) {
			System.out.println("Error....Please Enter Valid Number");
		}
		finally {
			System.out.println("Program Executed");
		}
	}

}
