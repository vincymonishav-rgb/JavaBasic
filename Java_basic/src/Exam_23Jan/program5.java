package Exam_23Jan;

import java.util.Scanner;

public class program5 {
	public static void main(String[] args) {
		Scanner SC=new Scanner(System.in);
		System.out.print("Enter the value:");
		int value=SC.nextInt();
		if(value>=0) {
			System.out.println("The number is positive"+value);
		}
			else {
				System.out.println("The number is negative"+value);
			}

	}
}
