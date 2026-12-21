package day4;
import java.util.*;
public class linkedlist {
public static void main(String[]args) {
	LinkedList<String> play=new LinkedList<>();
	play.add("song1");
	play.add("song2");
	play.addFirst("song3");
	System.out.println(play);
	play.addLast("song4");
	System.out.println(play);
	play.removeFirst();
	play.removeLast();
	System.out.println(play);
	
}
}
