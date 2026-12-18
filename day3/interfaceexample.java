package day3;
interface cal{
	double add();
	double sub();
}
class call implements cal{
	public double add(double a,double b) {
		System.out.println(a+b);
		return a+b;
	}
	public double sub(double a,double b) {
		System.out.println(a-b);
		return a-b;
	}
	public double add() {
		return 0;
	}
	public double sub() {
		return 0;
	}
	
}
public class interfaceexample {
	public static void main(String []arg) {
call r=new call();
r.add(10,10);

r.sub(10,10);
}
}
