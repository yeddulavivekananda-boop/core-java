package lambdaExpressions;
import java.util.stream.*;
public class streamDot {
public static void main(String [] args) {
	Stream<String> s=Stream.of("java","react","fluter");
	s.forEach(System.out::println);
}
}
