package vivek;

public class methodourloding {
static void dog() {
	System.out.println("hello");
}
static void dog(int a,int b) {
	System.out.println("he");
}
static void dog(int c,float d) {
System.out.println("me");
}
public static void main(String[]args) {
	dog();
	dog(10,20);
	dog(10,20f);
}
}
