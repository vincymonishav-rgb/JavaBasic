package Method;

public class area_shapes {
	public static void Square()
	{
		int a=5;
		int A=a*a;
		System.out.println("Area of Square:"+A);
		}
	public static void Rectangle()
	{
		int l=5;
		int b=3;
		int A=l*b;
		System.out.println("Area of Rectangle:"+A);
	}
	public static void Circle()
	{
		int r=4;
		float f=3.14f*(r*r);
		System.out.println("Area of Circle:"+f);
	}
	public static void Triangle()
	{
		int b=4;
		int h=6;
		float f=0.2f*b*h;
		System.out.println("Area of Triangle:"+f);
	}
	public static void main(String[] args) {
		area_shapes.Square();
		area_shapes.Rectangle();
		area_shapes.Circle();
		area_shapes.Triangle();
	}

}
