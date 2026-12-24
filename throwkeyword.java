package Day7;

public class throwkeyword {
public static void main(String[]args) {
	int age=19;
	if(age<18) {
		throw new ArithmeticException(
			"Not eligible for vote"
	);
}
	System.out.println("eligible for vote");
	}
}
