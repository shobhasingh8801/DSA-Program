package LinkedIn;

public class FindLengthOfLinkedList {
	public static void main(String[] args) {
		Node head = new Node(5);
		Node temp = head;
		for(int i = 10; i <= 50; i += 5) {
			Node newnode = new Node(i);
			temp.next = newnode;
			temp = newnode;
		}
		Length(head);
	}

	private static void Length(Node head) {
		Node temp = head;
		int count = 0;
		while(temp != null) {
			count++;
			temp = temp.next;
		}
		System.out.print(count + " ");
	}
}
