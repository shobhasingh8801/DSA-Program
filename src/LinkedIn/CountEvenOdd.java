package LinkedIn;

public class CountEvenOdd {
	public static void main(String[] args) {
		Node head = new Node(5);
		Node temp = head;
		for(int i = 10; i <= 50; i += 5) {
			Node newnode = new Node(i);
			temp.next = newnode;
			temp = newnode;
		}
		CountEvenAndOddNodes(head);
	}

	private static void CountEvenAndOddNodes(Node head) {
		int evenCount = 0, oddCount = 0;
		Node temp = head;
		while(temp != null) {
			if(temp.data % 2 == 0)
				evenCount++;
			else 
				oddCount++;
			temp = temp.next;
		}
		System.out.println("Even nodes " +evenCount);
		System.out.println("Odd nodes " +oddCount);
	}
}
