package vivek;
class clg{
	private String name;
	private int age;
	clg(String name,int age) {
		this.name=name;
		this.age=age;
	}
	String getName() {
		return name;
	}
	int getAge() {
		return age;
	}
	
}
public class encapsulation {
public static void main(String[]args) {
	clg l=new clg("vivek",21);
	String f=l.getName();
	int a=l.getAge();
	System.out.println(f);
	System.out.println(a);
}
}
