package LinkedLists;

class Node{
	int data;
	Node next;//reference to the next node s
	Node(int data){
		this.data=data;
		this.next=null;
	}
}
public class SingleLinkedList {
	Node head;// Important For Traversing
	public void  insert(int data) {
		Node newNode = new Node(data);//object of the class and create a new node store the value,whenever we create a new object it wi;; get an memory address
		if(head==null) {//Head node does not exist
			head=newNode;//firstnode
			
		}else {
			Node temp=head;//copy variable
			while(temp.next!=null) {//traverse to the last node (finding node which node has null value
				temp=temp.next;//traversing the list
			}
			temp.next=newNode;//new node linking to previous node
		}
	}
	 public void display() {
		 Node temp=head;
		 while (temp!=null) 
	        {
	            System.out.print(temp.data+"->");
	            temp=temp.next;
	        }
	        System.out.println("null");
	 }
	 
	public static void main(String []args) {
		SingleLinkedList list=new SingleLinkedList();
				list.insert(0);
				  list.insert(10);
			        list.insert(20);
			        list.insert(30);
			        list.insert(40);
			        list.display();
			    }
			}
		
	