package OOPS_Polymorphism;

import Method.Nonstatic;

public class nonstaticoverloading {
	public int add(int a, int b) {
		int c=a+b;
		return c;
	}
	public void add() {
		System.out.println("Hello");	
	}
	
	public String add(String a) {
		return a;
	}
	public static void main(String[] args) {
		nonstaticoverloading obj = new nonstaticoverloading();
		
		System.out.println(obj.add("vincy"));
		System.out.println(obj.add(4, 5));
		obj.add();
	}
}

	


