package Day6;
import java.util.*;
public class findminvalue {
public static void main(String[] args) {
	List<Integer> number=Arrays.asList(19,20,3,4);
	int min=number.stream()
			.min(Integer::compareTo)
			.orElseThrow();
	System.out.println(min);
	int mix=number.stream()
			.max(Integer::compareTo)
			.orElseThrow();
System.out.println(mix);
}
}
