package collectionframework;

import java.util.concurrent.ArrayBlockingQueue;

public class Oueue {
	public static void main(String[]args) { //ArrayBlockingQueue<datatype>Name=new ArrayBlockingQueue<datatype>(size);
		ArrayBlockingQueue<String>onlineshopping=new ArrayBlockingQueue<String>(7);
		
		onlineshopping.add("Amazon");
		onlineshopping.add("FlipKart");
		onlineshopping.add("Nykaa");
		onlineshopping.add("Myntra");
		onlineshopping.add("Ajio");
		onlineshopping.add("Meesho");
		onlineshopping.add("FirstCry");
		
		System.out.println(onlineshopping);
		
		onlineshopping.remove("Amazon");
		System.out.println(onlineshopping);
		
		//retrive..... System.out.println(Name.peek());
		
		System.out.println(onlineshopping.peek());
		
		//iterative....for(datatype x:Name) {
		
		for(String x:onlineshopping) {
			System.out.println(x);
		}
		
	}

}
