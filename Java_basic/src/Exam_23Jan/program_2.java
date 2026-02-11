package Exam_23Jan;

import java.util.Scanner;

public class program_2 {
	public static void main(String[] args) {
		Scanner SC=new Scanner(System.in);
		System.out.print("Enter your age:");
		int age=SC.nextInt();
		if(age>18) {
			System.out.println("Major"+age);
		}
			else {
				System.out.println("Minor"+age);
			}
	}
	

}
