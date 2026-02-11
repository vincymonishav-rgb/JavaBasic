package Practice_home;

public class ifelse_practice {
	public static void main(String [] args) {
		int a=10;
		int b=20;
		if(a>b) {
		System.out.println("a is greater than b");
	}
		else {
			System.out.println("a is lesser than b");
		}
		
		int x=10;
		int y=20;
		int z=30;
		if(x>y && x>z) {
			System.out.println("x is greater than y and z");
		}
		else if(x<y && x<z) {
			System.out.println("x is lesser than y and z");
		}
}
}