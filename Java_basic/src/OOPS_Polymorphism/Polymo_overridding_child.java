package OOPS_Polymorphism;

public class Polymo_overridding_child {
	public void message()
	{
		System.out.println("i am very tired");
	}
	public static void main(String[] args) {
		Polymo_overridding_parent obj=new Polymo_overridding_parent();
		obj.message();
		Polymo_overridding_child obj1=new Polymo_overridding_child();
		obj1.message();
		
	}

}
