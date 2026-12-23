package Day6;
import java.io.*;
public class Exceptionalexample {
public static void main(String[] args) {
	try {
		FileReader file=new FileReader("student.txt");
		System.out.println("file open by vivek");
		file.close();
	}
	catch(IOException e) {
		System.out.println (e.getMessage());
	}
}
}
