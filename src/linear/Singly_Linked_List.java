package linear;

class Node {
	int data;
	Node next;

	public Node(int data) {
		this.data = data;

	}
}

class Methods {
	static Node head = null;
	static int count = 0;

	public static void insertAtBeg(int data) {
		Node NewNode = new Node(data);
		if (head == null) {
			head = NewNode;
		} else {
			NewNode.next = head;
			head = NewNode;
		}
		count++;
	}

	public static void insertAtEnd(int data) {
		Node NewNode = new Node(data);
		Node temp = head;
		while (temp.next != null) {
			temp = temp.next;
		}
		temp.next = NewNode;
		count++;
	}

	public static void insertAtPos(int data, int pos) {
		Node NewNode = new Node(data);
		Node temp = head;
		int i = 1;
		while (i != pos) {
			temp = temp.next;
			i++;
		}
		NewNode.next = temp.next;
		temp.next = NewNode;
		count++;
	}

	public static void delAtPos(int pos) {
		Node temp = head;
		int i = 1;
		while (i != pos) {
			temp = temp.next;
			i++;
		}
		temp.next = temp.next.next;
		count--;
	}

	public static void delAtBeg() {
		head = head.next;
		count--;
	}

	public static void delAtEnd() {
		Node temp = head;
		while (temp.next.next != null) {
			temp = temp.next;
		}
		temp.next = null;
		count--;
	}

	public static void print() {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.next;
		}
		System.out.println("\ncount=" + count);
	}
}

public class Singly_Linked_List extends Methods {
	public static void main(String args[]) {
		insertAtBeg(0);
		insertAtBeg(1);
		insertAtBeg(2);
		insertAtBeg(3);
		insertAtBeg(4);
		insertAtEnd(8);
		insertAtEnd(9);
		insertAtPos(10, 3);
		insertAtPos(123, 5);
		print();
		delAtPos(3);
		print();
		delAtBeg();
		print();
		delAtEnd();
		print();
	}
}
