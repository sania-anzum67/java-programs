package LinkedLists;
import java.util.*;


public class FormatOfLinkedList {
	public static void main(String [] args) {
		LinkedList<String> List =new LinkedList<String>();
		List.addFirst("a");
		List.addFirst("is");
		System.out.println(List);
		List.addLast("list");
		List.add("sania");
		System.out.println(List);
		System.out.println(List.size());
		for(int i=0;i<List.size();i++) {
			System.out.print(List.get(i) +"->");
		}
		System.out.println("null");
		List.removeFirst();
		System.out.println(List);

		List.removeLast();
		System.out.println(List);

		List.remove(1);
		System.out.println(List);

		
	}

}
