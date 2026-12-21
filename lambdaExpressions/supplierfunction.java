package lambdaExpressions;
import java.util.function.Supplier;
import java.util.Random;
public class supplierfunction {
public static void main(String[]args) {
	Supplier<Integer> random=()->new Random().nextInt(10000);
	System.out.println(random.get());
}
}
