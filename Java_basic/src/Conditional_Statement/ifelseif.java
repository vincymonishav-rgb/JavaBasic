package Conditional_Statement;

public class ifelseif {
	public static void main(String [] args) {
		int a=30;
		int b=10;
		int c=90;
		if(a>b && a>c) { 
			System.out.println("a is greater than b and c");
		}
		else if(a<b && a<c) {
			System.out.println("a is lesser than b and c");	
		}
		else if(b>a && b>c) {
			System.out.println("b is greater than a and c");
		}
		else if(b<a && b<c) {
			System.out.println("b is lesser than a and c");
		}
		else if(c<a && c<b){
			System.out.println("c is geater than a and b");
		}
		else if(c>a && c>b){
			System.out.println("c is lesser than a and b");
		}
		}
		
		
	}


