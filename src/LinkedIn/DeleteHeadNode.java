package LinkedIn;

public class DeleteHeadNode {
	public static void main(String[] args) {
		Node head = new Node(5);
		Node temp = head;
		for(int i = 10; i <= 50; i += 5) {
			Node newnode = new Node(i);
			temp.next = newnode;
			temp = newnode;
		}
		System.out.println("Before Deleting Head node...");
		printData(head);
		System.out.println("After Deleting Head node...");
		head = deleteHead(head);
		printData(head);
		
//		temp = head;
//		while(temp != null) {
//			System.out.print(temp.data + " ");
//			temp = temp.next;
//		}
//		System.out.println();
	}

	private static void printData(Node head) {
		Node temp = head;
		while(temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.next;
		}
		System.out.println();
	}

	private static Node deleteHead(Node head) {
		if(head == null)
			return null;
		head = head.next;
		return head;
	}
}
