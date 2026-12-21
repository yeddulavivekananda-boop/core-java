package lambdaExpressions;
import java.util.function.Function;
public class functionfunctionexample {
public static void main(String[]args) {
	Function<Integer,Integer> n1=n->n+10;
	Function<Integer,Integer> n2=n->n*2;
	System.out.println(n1.andThen(n2).apply(5));
	System.out.println(n1.compose(n2).apply(2));
}
}
