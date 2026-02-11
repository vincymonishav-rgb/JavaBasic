package OOPS_Hierarchicalinheritance;

public class inheri_grandchild extends inheri_parent {
	public static void maths()
	{
		System.out.println("Arithmeic,Shapes");
	}
	public static void main(String[] args) {
		inheri_grandchild obj=new inheri_grandchild();
		obj.maths();
		obj.Square();
		obj.Rectangle();
		inheri_child obj1=new inheri_child();
		obj1.addition();
		obj1.subtraction();
		
	}

}