package Method;

import java.util.Scanner;
		//Scanner Name=new Scanner(System.in);

public class Scan {
	public static void main(String [] args) {
		Scanner SC=new Scanner(System.in);
		System.out.print("Enter your name:");
		String name=SC.nextLine();
		System.out.print("Enter your age:");
		int age=SC.nextInt();
		System.out.print("Enter your contactNo:");
		int No=SC.nextInt();
		System.out.print("Enter your state:");
		String state=SC.nextLine();
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
		System.out.println("contactNo:"+No);
		System.out.println("State:"+state);
		SC.close();
	}		
	
}
