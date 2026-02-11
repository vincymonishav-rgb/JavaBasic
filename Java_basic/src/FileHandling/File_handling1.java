package FileHandling;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class File_handling1 {
	public static void main(String[] args) throws IOException {
		File f=new File("file.txt");
		FileReader fr=new FileReader(f);
		BufferedReader bw=new BufferedReader(fr);
		String names;
		while((names=bw.readLine())!=null)
		{
			System.out.println(names);
		}
	}

}
