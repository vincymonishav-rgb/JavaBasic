package OOPS_Multilevelinheritance;

public class multiinheri_gandchild extends multiinheri_child{
	public static void Animals()
	{
		System.out.println("Lion is the king of forest");
	}
	public static void main(String[] args) {
		multiinheri_gandchild obj=new multiinheri_gandchild();
		obj.Animals();
		obj.sound();
		obj.animals();
		
	}

}
