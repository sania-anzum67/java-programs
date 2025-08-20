package Arrays;

import java.lang.reflect.Array;
import java.util.Scanner;

public class InsertionOfArray {

			void  begin()
			{
				Scanner sc=new Scanner(System.in);
				System.out.println("enter number of elements in n:" );
				int n= sc.nextInt();
				int a[]=new int[n];
				System.out.println("enter elements:");

				for(int i=0;i<n;i++)
				{
					a[i]=sc.nextInt();
				}
				for(int i=0;i<n;i++) {
					System.out.println("element:"+a[i]);
				}
				System.out.println("insert element at zero");
				for(int i=n-1;i>=1;i--)
				{
					a[i]=a[i-1];
				}
				System.out.println("element at index 0:");
				int newEle=sc.nextInt();
				a[0]=newEle;
				for(int i=0;i<n;i++) {
				System.out.println(a[i]);
			}
			}
			void middle()
			{
				Scanner sc=new Scanner(System.in);
				System.out.println("enter number of elements in n:" );
				int n= sc.nextInt();
				int a[]=new int[n];
				System.out.println("enter elements:");

				for(int i=0;i<n;i++)
				{
					a[i]=sc.nextInt();
				}
				for(int i=0;i<n;i++) {
					System.out.println("element:"+a[i]);
				}
				System.out.println("insert element at x position");
				System.out.println("eneter value of x:");
				int x=sc.nextInt();
				System.out.println("insert element at x");
				for(int i=n-1;i>=x;i--)
				{
					a[i]=a[i-1];
				}
				System.out.println("element at index x:");
				int newEle=sc.nextInt();
				a[x]=newEle;
				for(int i=0;i<n;i++) {
				System.out.println(a[i]);

				}
			}
			void end()
			{
				Scanner sc=new Scanner(System.in);
				System.out.println("enter number of elements in n:" );
				int n= sc.nextInt();
				int a[]=new int[n];
				System.out.println("enter elements:");

				for(int i=0;i<n;i++)
				{
					a[i]=sc.nextInt();
				}
				for(int i=0;i<n;i++) {
					System.out.println("element:"+a[i]);
				}
				System.out.println("insert element at last");
				for(int i=0;i<n-1;i++)
				{
					a[i]=a[i+1];
				}
				System.out.println("element at index end:");
				int newEle=sc.nextInt();
				a[n-1]=newEle;
				for(int i=0;i<n;i++) {
				System.out.println(a[i]);
			}
			}
			public static void main(String[] args) {
				Scanner sc=new Scanner(System.in);
				System.out.println("enter 1 for inserting at begginging 2 for middle 3 for end:");
				int c=sc.nextInt();
				switch(c)
				{
				case 1:
				{
					InsertionOfArray b=new InsertionOfArray();
					b.begin();
					break;
				}
				case 2:
				{
				 InsertionOfArray m =new InsertionOfArray();
					m.middle();
					break;
				}
				case 3:
				{
					InsertionOfArray e=new InsertionOfArray();
					e.end();
					break;
				}
				default:
					System.out.println("enter valid choice");
				}
			}

		}
	
		
