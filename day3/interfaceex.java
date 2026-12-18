package day3;
interface plant{
	void sound();
	void eat();
}
class Ant implements plant{
	public void sound() {
		System.out.println("dog eat");
	}
	public void eat() {
		System.out.println("cat eat");
	}
}
public class interfaceex {
public static void main(String[]args) {
	Ant a=new Ant();
	a.sound();
	a.eat();
	
}
}
