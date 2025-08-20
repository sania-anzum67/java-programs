package Arrays;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ArrayListBinarySearch {
	 public static void main(String[] args) {
	        ArrayList<Integer> list=new ArrayList<>();
	        Scanner sc = new Scanner(System.in);  
	        list.add(20);
	        list.add(30);
	        list.add(50);
	        list.add(60);
	        list.add(70);
	        list.add(80);
	        list.add(90);
	        list.add(100);
	        list.add(200);
	        list.add(250);
	        System.out.println("List:" +list);
	        System.out.println("enter the element to search:");
	        int n=sc.nextInt();
	        int index=Collections.binarySearch(list,n);
	        System.out.println("found at index:" +index);

}
}
