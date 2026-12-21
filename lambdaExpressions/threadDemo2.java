package lambdaExpressions;
@FunctionalInterface
interface Aessage{
	void show();
}
public class threadDemo2 {
public static void main(String [] args) {
	Aessage m=new Aessage() {
		public void show() {
			System.out.println("i am sanjay");
		}
	};
	m.show();
}
}
