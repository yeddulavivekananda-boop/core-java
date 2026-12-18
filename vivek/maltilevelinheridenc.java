package vivek;
class d{
	void run() {
		System.out.println("runing");
	}
}
class e extends d{
	void stop() {
		System.out.println("stop");
	}
}
class c extends b{
	void dance() {
		System.out.println("dancing");
	}
}
public class maltilevelinheridenc {
	public static void main(String[] args) {
		 c C=new c();
		C.run();
		 C.stop();
		 C.dance();
	}
}
