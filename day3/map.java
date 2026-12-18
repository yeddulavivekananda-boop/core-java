package day3;
import java.util.*;
public class map {
public static void main(String[]args) {
	Map<Integer,String> s=new HashMap<>();
	s.put(101, "vivek");
	s.put(102, "ram");
	s.put(103, "money");
	System.out.println(s);
	System.out.println(s.get(101));
	System.out.println(s.containsKey(102));
	System.out.println(s.containsValue("money"));
	System.out.println(s.size());
	s.remove(103);
	System.out.println(s);
}
}
