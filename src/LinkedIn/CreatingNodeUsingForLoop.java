package LinkedIn;

public class CreatingNodeUsingForLoop {
	public static void main(String[] args) {
		Node head = new Node(10);
		Node temp = head;
		for(int i = 20; i <= 50; i+=10) {
			Node newnode = new Node(i);
			temp.next = newnode;
			temp=newnode;
		}
		temp = head;
		while(temp != null) {
			System.out.println(temp.data);
			temp = temp.next;
		}
	}
}
