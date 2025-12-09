package test.java;
import java.util.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
public class file {

	public static void main(String[] args) {
String path="C:\\Users\\user\\Pictures\\Saved Pictures\\java.txt";
File file =new File(path);
FileWriter write =null;
BufferedWriter writer2=null;
try {
	boolean newFile = file.createNewFile();
	FileWriter writer = new FileWriter(path);
	BufferedWriter writer21 =new BufferedWriter(writer);
	writer21.write("Hello world");
writer21.flush();
}
catch(Exception e){
e.printStackTrace();
}
}
	}


