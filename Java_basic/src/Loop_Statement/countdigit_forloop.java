package Loop_Statement;

public class countdigit_forloop {
		  public static void main(String[] args) {
			  int count=0;
			  int num=1234;
			  
			  while(num!=0) {
				  num=num/10;
				  count++;		  
		  }
			  System.out.println("The number of digit:" +count);
		    
		  }
}
