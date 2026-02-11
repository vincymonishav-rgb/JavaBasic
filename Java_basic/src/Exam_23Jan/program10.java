package Exam_23Jan;

import java.util.HashMap;

public class program10 {
	public static void main(String [] args) {
		HashMap<Float,Double>data=new HashMap<Float,Double>();
		data.put(0.1f,11.11);
		data.put(1.1f, 22.22);
		data.put(1.2f,33.33);
		data.put(1.3f, 11.55);
		data.put(1.7f,16.61);
		System.out.println(data);
		
		for(Float x:data.keySet()) {
			System.out.println(x+"="+data.get(x));
		}
		System.out.println(data.keySet());
		data.remove(1.3f,11.55);
		System.out.println(data);
	}
	

}
