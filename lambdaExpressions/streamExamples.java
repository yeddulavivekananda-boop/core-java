package lambdaExpressions;
import java.util.*;
import java.util.stream.Collectors;
public class streamExamples {
public static void main(String[] args) {
	List<Integer> num=Arrays.asList(10,20,30,40);
	String result=num.stream()
			.filter(n->n>20)
			.map(String::valueOf)
			.collect(Collectors.joining(" "));
	System.out.println(result);
}

}
