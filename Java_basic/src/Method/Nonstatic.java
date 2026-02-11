package Method;

public class Nonstatic {
		public int add() {
			int a=10;
			int b=10;
			return a+b;
		}
		public String msg() {
			String c="HELLO";
			return c;
		}
		public void commnt() {
			System.out.println("Hi, Hello");
		}
		public static void main(String[] args) {
			Nonstatic obj=new Nonstatic();
			System.out.println(obj.add());
			System.out.println(obj.msg());
			obj.commnt();
		}
	}


