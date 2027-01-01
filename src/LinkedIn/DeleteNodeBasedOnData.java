package LinkedIn;

public class DeleteNodeBasedOnData {
	public static void main(String[] args) {
		Node head = new Node(5);
		Node temp = head;
		for (int i = 10; i <= 50; i += 5) {
			Node newnode = new Node(i);
			temp.next = newnode;
			temp = newnode;
		}
		System.out.println("Before deleting the node based On data");
		printData(head);

		head = deleteBasedOnData(head, 100);

		System.out.println("After deleting the node based On data");
		printData(head);
	}

	private static void printData(Node head) {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.next;
		}
		System.out.println();
	}

	private static Node deleteBasedOnData(Node head, int data) {
		if (head == null)
			return null;
		else if (head.data == data)
			return head.next;
		Node temp = head;
		while (temp.next != null) {
			if (temp.next.data == data) {
				temp.next = temp.next.next;
				return head;
			}
			temp = temp.next;
		}
		System.out.println("Data Not Found");
		return head;
	}
}
