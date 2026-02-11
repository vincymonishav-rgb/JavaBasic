package OOPS_SingleInheritance;

public class inheitance_child extends inheritance_parent {
	public static void addition()
	{
		int a=10;
		int b=10;
		int c=a+b;
		System.out.println("sum of two num:"+c);
}
	public static void subtraction()
	{
		int a=20;
		int b=20;
		int c=a-b;
		System.out.println("diff of two num:"+c);
	}
	public static void main(String[] args) {
		inheitance_child obj=new inheitance_child();
		obj.Square();
		obj.Rectangle();
		obj.addition();
		obj.subtraction();
		
	}
}
