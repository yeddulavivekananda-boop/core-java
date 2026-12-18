package day3;
import java.util.*;
public class arraylist {
public static void main(String[]args) {
	ArrayList<String> s=new ArrayList<>();
	s.add("vivek");
	s.add("sai");
	s.add("priya");
	s.add("manasa");
	System.out.println("student"+s);
	System.out.println(s.get(0));
	s.set(1, "kiran");
	System.out.println("student"+s);
	s.remove("vivek");
	System.out.println("student"+s);
	System.out.println("size"+s.size());
	System.out.println("is vivek present"+s.contains("vivek"));
}
}
