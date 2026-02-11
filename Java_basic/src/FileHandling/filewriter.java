package FileHandling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class filewriter {
	public static void main(String[] args) throws IOException {
		File f=new File("file1.txt");
		FileWriter fr=new FileWriter(f);
		BufferedWriter bw=new BufferedWriter(fr);
		bw.newLine();
		bw.write("apple");
		bw.newLine();
		bw.write("orange");
		bw.newLine();
		bw.write("mango");
		bw.close();
		}

}


