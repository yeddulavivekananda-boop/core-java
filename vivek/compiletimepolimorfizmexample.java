package vivek;
class math{
	void add(int a) {
		System.out.println(a);
	}
	void add(float a,float b) {
		System.out.println(a+b);
	}
	void add(String a ) {
		System.out.println(a);
	}
}
public class compiletimepolimorfizmexample {
public static void main(String[]args) {
	math m=new math();
	m.add(10);
	m.add(1.5f,20.2f);
	m.add("vivek");
}
}
