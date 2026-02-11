package Method;

public class Area_nonstatic {
	public int Square() {
		int a=3;
		return a*a;
	}
	public int Rectangle() {
		int l=3;
		int b=4;
		return l*b;
	}
	public static void main(String[] args) {
		//classname objectname=new classname();
		Area_nonstatic obj=new Area_nonstatic();
		System.out.println("Area of Square:"+obj.Square());
		System.out.println("Area of Square:"+obj.Rectangle());
	}
	

}
