package ConditionalStatements;
import java.util.Scanner;

public class CompositeNum {
	
		public static void main(String [] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("enter wher to start numbers and where to end");
			int n1= sc.nextInt();
			int n2 = sc.nextInt();
			if(n1<=n2) {
//				System.out.println("not composite");
			int count=0;
				for(int i=n1; i<=n2 ;i++) {
					int c=0;
					for (int j =1;j<=i;j++) {
						if(i%j==0) {
							c =c+1;
						}
					}
					if(c>2) {
							System.out.println("composite:" +i);
						}else {
							System.out.println("not composite " );
					}
				}
					
	        
		}

		}
}
