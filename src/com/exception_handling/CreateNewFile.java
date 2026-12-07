package com.exception_handling;

import java.io.FileReader;
import java.io.IOException;
import java.io.File;

public class CreateNewFile {

	public static void main(String[] args) throws IOException, InterruptedException {
//
//		File f=new File("C:\\Users\\ADMIN\\OneDrive\\Desktop\\java programs\\first_corejava_vcube\\src\\NewFile.txt");
//		
//		f.createNewFile();
		
		FileReader f1=new FileReader("C:\\\\Users\\\\ADMIN\\\\OneDrive\\\\Desktop\\\\java programs\\\\first_corejava_vcube\\\\src\\\\NewFile.txt");
		int i=f1.read();
		
		while(i!=-1) {
			System.out.print((char)i);
			i=f1.read();
			Thread.sleep(100);
		}
	}

}
