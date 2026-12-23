package Day6;
import java.util.*;
public class sortedarder {
public static void main(String[]args) {
	List<Integer> num=Arrays.asList(9,1,2,3,5,4);
	num.stream()
	.sorted()
	.forEach(System.out::println);
	System.out.println("\n");
	num.stream()
	.sorted(Comparator.reverseOrder())
	.forEach(System.out::println);
}
}
