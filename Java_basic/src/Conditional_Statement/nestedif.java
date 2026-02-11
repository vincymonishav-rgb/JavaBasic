package Conditional_Statement;

public class nestedif {
	public static void main(String [] args) {
		int mark=20;
		if (mark>=50) {
			if(mark>=60) {
				System.out.println("good mark");
			}
		System.out.println("pass");
		}
		else {
			System.out.println("fail");
		}
	}

}
