package Arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class DuplicatesArray {
	public static void main(String[] args) {
		ArrayList<String> names=new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		int c=1;
		while(c==1) {
        System.out.print("Enter a name: ");
        String name = sc.nextLine();
        if(!names.contains(name))
        {
        names.add(name); 
        }else {
        	System.out.print("Duplicate are not allowed ");
        }	
        System.out.println();
        
        System.out.print("Enter 1 to add another name OR 0 to stop: ");
        c = sc.nextInt();
        sc.nextLine(); 
		}
	    System.out.println("enter the name  to search:");
        String name=sc.nextLine();
        int index=Collections.binarySearch(names,name);
       System.out.println("found at index:" +index);


}
}

