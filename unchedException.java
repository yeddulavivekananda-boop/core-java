package Day7;
class InvalidAgeExseption extends RuntimeException{
	InvalidAgeExseption(String message){
		super(message);
	}
}
public class unchedException {
static void checkAge(int age) {
	if(age<18) {
		throw new InvalidAgeExseption("Age must be 18 or above");
	}
	System.out.println("registation is complete");
}
public static void main(String[] args) {
	try {
		checkAge(16);
	}
	catch(InvalidAgeExseption e) {
		System.out.println(e.toString());
		System.out.println(e.getMessage());
	}
}
}
