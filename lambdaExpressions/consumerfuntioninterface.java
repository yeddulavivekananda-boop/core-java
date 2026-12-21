package lambdaExpressions;
import java.util.function.Consumer;
public class consumerfuntioninterface {
public static void main(String[]arg) {
	Consumer<String> s=name->System.out.println("name:"+ name);
	s.accept("vivek");
	Consumer<Integer> s1= marks->System.out.println("marks:"+marks);
	s1.accept(85);
}
}
