package Day6;
import java.util.*;
public class duplicatEliments {
public static void main(String[]args) {
	List<Integer>num=Arrays.asList(10,20,30,10,20,30);
	num.stream()
	.distinct()
	.forEach(System.out::println);
}
}
