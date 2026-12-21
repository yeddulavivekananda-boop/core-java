package lambdaExpressions;
import java.util.*;
public class streammethod {
public static void main(String[]arg) {
	List<Integer> num=Arrays.asList(10,20,30,45,50);
	num.stream()
	.filter(n->n >20)
	.forEach(System.out::println);
}
}
