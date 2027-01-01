package LinkedIn;

public class DeleteLastNode {
	public static void main(String[] args) {
		Node head = new Node(5);
		Node temp = head;
		for(int i = 10; i <= 50; i += 5) {
			Node newnode = new Node(i);
			temp.next = newnode;
			temp = newnode;
		}
		System.out.println("Before deleteing Last Node");
		printData(head);
		
		head = deleteLastNode(head);
		
		System.out.println("After deleteing Last Node");
		printData(head);
	}

	private static void printData(Node head) {
		Node temp = head;
		while(temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.next;
		}
		System.out.println();
	}

	private static Node deleteLastNode(Node head) {
		if(head == null)
			return null;
		else if(head.next == null)
			return null;
		Node temp = head;
		while(temp.next.next != null) {
			temp = temp.next;
		}
		temp.next = null;
		
		return head;
	}
}
