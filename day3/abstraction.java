package day3;
abstract class animal{
	abstract void sound();
	void eat() {
		System.out.println("animal is eating");
	}
}
class dog extends animal{
	void sound() {
		System.out.println("dog barks");
	}
}
class cat extends animal{
	void sound() {
		System.out.println("cat miow");
	}
}
public class abstraction {
public static void main(String[] args) {
	dog d=new dog();
	d.sound();
	d.eat();
	cat c=new cat();
	c.sound();
}
}
