package Exception_ErrorHandling;

public class Exception2 {
	public static void main(String[] args) {
		try {
			String a="ABCEFGHIJKLMNOPQ";
			System.out.println(a.charAt(20));
		}
		catch(StringIndexOutOfBoundsException e) {
			System.out.println("Error.....");
		}
		catch(Exception e) {
			System.out.println(e);
		}
		finally {
			System.out.println("Program Executed");
		}
	}

}
