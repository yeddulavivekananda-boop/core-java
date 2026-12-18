package vivek;

public class global {
 int age;
 String clg;
 global( int age,String clg){
	this.age=age;
	this.clg=clg;
 }
 void display() {
	 System.out.println(age);
	 System.out.println(clg);
 }
public static void main(String[]args) {
	global g=new global(25,"sv");
	g.display();
	global g1=new global(25,"svpcet");
	g1.display();
	
	
}
}
