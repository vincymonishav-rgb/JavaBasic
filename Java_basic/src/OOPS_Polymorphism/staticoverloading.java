package OOPS_Polymorphism;

public class staticoverloading {
	public static void value()
	{
		System.out.println("Vincy, Alan, Lenin");
	}
	public static void value(int a)
	{
		System.out.println(a);
	}
	public static void value(int a,int b,int c)
	{
		int d=a+b+c;
		System.out.println("Sum of:"+d);
	}
	public static void main(String[] args) {
		staticoverloading.value();
		staticoverloading.value(18);
		staticoverloading.value(8,5,2);
		
		
	}

}
