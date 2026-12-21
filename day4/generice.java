package day4;

class box<T> {
	private T value;

	public void setValue(T value) {
		this.value = value;
	}

	public T getValue() {
		return value;
	}
}

public class generice {
	public static void main(String[] arg) {
		box<Integer> b=new box<>();
		b.setValue(100);
		System.out.println(b.getValue());
		box<String> b1=new box<>();
		b1.setValue("vivek");
		System.out.println(b1.getValue());
		
	}
}