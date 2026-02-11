package Exam_23Jan;

import java.util.ArrayList;

public class program6 {
	public static void main(String [] args) {
		ArrayList<Integer> Mark=new ArrayList<Integer>();
			Mark.add(90);
			Mark.add(80);
			Mark.add(50);
			Mark.add(20);
			Mark.add(70);
			System.out.print(Mark);
			for(i=1;i<=100;);
			if(mark>=90) {
				System.out.println("pass" + " highest");
		     }
			else if(mark>=75) {
				System.out.println("pass" + " average");
			}
			
			else if(mark>=40) {
				System.out.println("pass" + " low");
			}
			else {
				System.out.println("Fail");
			}
}
}
