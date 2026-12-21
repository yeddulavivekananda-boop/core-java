package lambdaExpressions;
import java.util.function.Predicate;
public class lambdainterface {
public static void main(String[]args) {
	Predicate<Integer>CheckEven=n->n%2==0;
	System.out.println(CheckEven.test(10));
	System.out.println(CheckEven.test(25));
}
}
