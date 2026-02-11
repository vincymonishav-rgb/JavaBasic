package collectionframework;

import java.util.TreeSet;
/*Set 3 types
	1.Tree set    //TreeSet<datatype>Name=new TreeSet<datatype>(); if we add new data the data will be add in first,
	2.Hash Set		//HashSet<datatype>Name=new HashSet<datatype>(); (hash and linkedhash)&
	3.LinkedHash Set*/	//LinkedHashSet<datatype>Name=new LinkedHashSet<datatype>();if we add new data the data will be add in last ,

public class Set {
	public static void main(String[] args) {
	TreeSet<Integer>Number=new TreeSet<Integer>();
	Number.add(1);
	Number.add(2);
	Number.add(3);
	Number.add(4);
	Number.add(5);
	Number.add(6);
	System.out.println(Number);
	
	Number.remove(5);
	Number.add(7);
	System.out.println(Number);
 
	for(Integer x:Number) {
		System.out.println(x);
	}
}
}