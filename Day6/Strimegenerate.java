package Day6;
import java.util.stream.*;
public class Strimegenerate {
public static void main(String[]args) {
	Stream.generate(()->"java")
	.limit(5)
	.forEach(System.out::println);
}
}
