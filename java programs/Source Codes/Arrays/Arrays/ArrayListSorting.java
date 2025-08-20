package Arrays;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ArrayListSorting {
	public static void main(String[] args) {
        ArrayList<String> names=new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int c=1;
        while(c==1) {
        	  System.out.print("Enter a name: ");
              String name = sc.nextLine();
              names.add(name); 

              System.out.print("Enter 1 to add another name OR 0 to stop: ");
              c = sc.nextInt();
              sc.nextLine(); 
          }
          System.out.println("\nFinal List of Names:");
          for (String n : names) {
              System.out.println(n);
          }
          System.out.println("enter the name  to search:");
	        String N=sc.nextLine();
	        int index=Collections.binarySearch(names,N);
	        System.out.println("found at index:" +index);
	        Collections.sort(names);
	         System.out.println("found at index:" +names);
	         
          

}
}