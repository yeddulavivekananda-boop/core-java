package lambdaExpressions;

public class thread {
	public static void mainString(String[]args) {
		Runnable r=()->{
		System.out.println("hello ");
		};
		//t.start();
		r.run();
	}

}
