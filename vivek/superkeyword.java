package vivek;
class f{
	int num=100;
	void run() {
		System.out.println("runing");
	}
}
class g extends f{
	int num=200;
	void stop() {
		System.out.println("stope");
		System.out.println(super.num);
	}
}
public class superkeyword {
	public static void main (String[]args) {
		g G=new g();
		G.run();
		G.stop();
	}

}
