package lambdaExpressions;
import java.util.function.Predicate;
public class functionalinterface {
public static void main(String []arge) {
	Predicate<Integer> result =marks->marks>=40;
	System.out.println("student1"+result.test(30));
	System.out.println("student2"+ result.test(50));
}
}
