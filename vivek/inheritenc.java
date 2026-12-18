package vivek;
class a{
	void run() {
		System.out.println("runing");
	}
	void call() {
		System.out.println("vivek");
		System.out.println("vivek"); 
	}
}
class b extends a{
	void stop() {
		System.out.println("stop");
	}
}
public class inheritenc {
public static void main(String[] args) {
 b B=new b();
 B.run();
 B.stop();
 B.call();

}
}
