package Day7;

import java.io.*;


public class throwkeywordExample {
	static void readFile() throws IOException {
		FileReader file = new FileReader("student.txt");
		file.close();
	}

	public static void main(String[] args) {
		try {
			readFile();
		} catch (IOException e) {
			System.out.println("file error");
		}
	}
}
