package day3;
import java.util.*;
public class listinterface {
public static void main(String[]args) {
	Set<String> name=new HashSet<>();
	name.add("vivek");
	name.add("arr");
	name.add("sunil");
	System.out.println(name);
	System.out.println(name.contains("arr"));
	name.remove("vivek");
	System.out.println(name);
	System.out.println(name.isEmpty());
name.clear();
System.out.println(name);
}
}
