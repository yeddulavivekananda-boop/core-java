package day4;
import java.util.*;
public class treelist {
public static void main(String[]args) {
	TreeSet<Integer>set=new TreeSet<>();
	set.add(20);
	set.add(40);
	set.add(10);
	System.out.println(set);
	System.out.println(set.higher(20));
	System.out.println(set.higher(30));
	System.out.println(set.lower(30));
}
}
 