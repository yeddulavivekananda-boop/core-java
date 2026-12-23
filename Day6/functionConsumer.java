package Day6;
import java.util.function.Consumer;
public class functionConsumer {
static void display(String name) {
	System.out.println(name);
}
public static void main(String[]args) {
	Consumer<String> c=functionConsumer::display;
	c.accept("java");
}
}
