package LinkedIn;

public class DeleteNthNode {
	public static void main(String[] args) {
		Node head = new Node(5);
		Node temp = head;
		for(int i = 10; i <= 50; i += 5) {
			Node newnode = new Node(i);
			temp.next = newnode;
			temp = newnode;
		}
		System.out.println("Before Deleting Nth Node");
		printData(head);
		head = deleteNthNode(head, 11);
		System.out.println("After Deleting Nth Node");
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

	private static Node deleteNthNode(Node head, int target) {
		if(head == null || target <= 0)
			return head;
		if(target == 1) {
			return head.next;
		}
		Node temp = head;
		int count = 1;
		while(temp.next != null && count < target - 1) {
			temp = temp.next;
			count++;
		}
		if(temp.next == null)
			return head;
		temp.next = temp.next.next;
		return head;
	}
}
