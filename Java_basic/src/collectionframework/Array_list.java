package collectionframework;

import java.util.ArrayList;
							//ArrayList<datatype>name=new ArrayList<datatype>();
public class Array_list {
	public static void main(String [] args) {
		//ArrayList<Integer>a=new ArrayList<Integer>();
		
		//add....
		
		/*a.add(1);
		a.add(2);
		a.add(3);
		a.add(4);
		a.add(5);
		a.add(6);
		System.out.println(a);
		System.out.println(a.size());
		
		//remove....
	a.remove(0);
	System.out.println(a);
	System.out.println(a.size());
	
		//retrive...
	
	System.out.println(a.get(2));
	
	//iterative....
	
		for(Integer x:a) {
			System.out.println(x);
		}*/
		
		/*ArrayList<String>a=new ArrayList<String>();
		a.add("Aa");
		a.add("Ee");
		a.add("Ii");
		a.add("Oo");
		a.add("Uu");
		System.out.println(a);
		System.out.println(a.size());
		
		for(String x:a) {
			System.out.println(x);
		}*/
		
		ArrayList<Character>a=new ArrayList<Character>();
		
		a.add('a');
		a.add('c');
		a.add('y');
		a.add('f');
		a.add('v');
		a.add('z');
		a.add('i');
		a.add('h');
		a.add('n');
		System.out.println(a);
		System.out.println(a.size());
		
		a.remove(0);
		a.remove(2);
		a.remove(3);
		a.remove(4);
		System.out.println(a);
		
		a.add(0, 'v');
		a.add(1,'i');
		a.add(2,'n');
		a.add(3,'c');
		a.add(4,'y');
		System.out.println(a);
		
		a.remove(5);
		a.remove(5);
		a.remove(5);
		a.remove(5);
		a.remove(5);
		System.out.println(a);
			
	}

}
