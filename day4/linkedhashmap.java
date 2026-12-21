package day4;
import java.util.*;
public class linkedhashmap {
public static void main(String[]args) {
	 LinkedHashMap<Integer,String> set=new LinkedHashMap<>();
	set.put(10, "vivek");
	set.put(30, "ram");
	System.out.println(set);
	System.out.println(set.containsKey(10));
	System.out.println(set.containsValue("ram"));
	System.out.println(set.size());
	set.remove(10);
	System.out.println(set);
	set.replace(30, "rani");
System.out.println(set);
System.out.println(set.getOrDefault(10,"not found"));
Object[] keys = set.keySet().toArray();
for(int i=0;i<keys.length;i++) {
	Integer key=(Integer)keys[i];
	String value=set.get(key);
	System.out.println("Id "+ key+" name "+ value);
}
set.clear();
System.out.println(set);

}
}
