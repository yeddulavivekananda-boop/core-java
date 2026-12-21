package day4;
class boxx<T,L>{
	private T name;
	private L value;
	public void setValue(T name,L value) {
	this.value=value;
	this.name=name;
}
	public T getname() {
		return name;
	}
	public L getValue() {
		return value;
	}
} 
public class genericexample {
public static void main(String[]args) {
	boxx<Integer,String> b=new boxx<>();
	b.setValue(100,"vivek");
	System.out.println(b.getValue()+b.getname());
	boxx<String,Integer> b1=new boxx<>();
	b1.setValue("ram",200);
	System.out.println(b1.getValue());
} 
}
