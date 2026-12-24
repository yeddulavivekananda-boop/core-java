package Day7;
import javax.print.attribute.SetOfIntegerSyntax;
public class numberformatexceptions {
public static void main(String[] args) {
	String value="abc";
	try {
		int number=Integer.parseInt(value);
		System.out.println(number);
	}
	catch(NumberFormatException e){
		System.out.println("invalid number format");
		System.out.println(e.getMessage());
	}
}
}
