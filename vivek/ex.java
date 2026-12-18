package vivek;

class animal{
	void legs() {
		System.out.println("animal have 4 legs");
	}
} 
 
class dog extends animal{
	void leg() {
		System.out.println("8");
	}
}
class cat extends animal{
	void colour() {
		System.out.println("blue");
	}
}

public class ex {
public static void main(String[] args) {
	dog d=new dog();
	d.legs();
	d.leg();
	cat c= new cat();
	c.legs();
	c.colour();
}
}
