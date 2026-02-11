package Exam_23Jan;

import java.util.ArrayList;
import java.util.TreeMap;

public class program9 {
	public static void main(String [] args) {
		ArrayList<String>Name=new ArrayList<String>();
		Name.add("Alan");
		Name.add("Bala");
		Name.add("Cala");
		Name.add("David");
		Name.add("Ela");
		Name.add("Fancy");
		System.out.println(Name);
		
	for(String x:Name) {
		System.out.println(x);
	}
	
			TreeMap<String,Integer>Mark=new TreeMap<String,Integer>();
				
			Mark.put("Alan",95);
			Mark.put("Bala",90);
			Mark.put("Cala",75);
			Mark.put("David",80);
			Mark.put("Ela",65);
			Mark.put("Fancy",70);
			
			for(String x:Mark.keySet())
			{
				System.out.println(x+"="+Mark.get(x));
			}
}

}