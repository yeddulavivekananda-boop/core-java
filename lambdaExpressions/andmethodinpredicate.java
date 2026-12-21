package lambdaExpressions;
import java.util.function.Predicate;
public class andmethodinpredicate {
public static void main(String[]args) {
	Predicate<Integer> run=marks-> marks>=10;
	Predicate<Integer>runs=marks-> marks<50;
	System.out.println(run.and(runs).test(20) );
	System.out.println(run.and (runs).test(9));
	System.out.println(run.or (runs).test(10));
	System.out.println(run.negate().test(5));
}
}
