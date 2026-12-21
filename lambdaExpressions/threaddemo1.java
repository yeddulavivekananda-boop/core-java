package lambdaExpressions;
interface Caluculater{
	int multiply(int a,int b);
}
public class threaddemo1 {
public static void main(String[]args) {
	Caluculater c=(a,b)->a*b;
	System.out.println(c.multiply(10,10));
}
}
