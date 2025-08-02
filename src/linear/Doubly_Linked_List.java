package linear;

class node {
	int data;
	node next;
	node prev;

	public node(int data) {
		this.data = data;
	}
}

class methods {
	static node head = null;
	static node tail = null;
	static int c = 0;

	public static void beg(int data) {
		node newnode = new node(data);
		if (head == null) {
			head = newnode;
			tail = newnode;
			c++;
		} else {
			newnode.next = head;
			head.prev = newnode;
			head = newnode;
			c++;
		}
	}

	public static void end(int data) {
		if (head == null) {
			beg(data);
		} else {
			node newnode = new node(data);
			tail.next = newnode;
			newnode.prev = tail;
			tail = newnode;
			c++;
		}
	}

	public static void pos(int data, int pos) {
		if (pos > c) {
			System.out.println("invalid position");
		} else {
			node newnode = new node(data);
			node temp = head;
			int i = 1;
			while (i != pos) {
				temp = temp.next;
				i++;
			}
			newnode.next = temp.next;
			temp.next.prev = newnode;
			temp.next = newnode;
			newnode.prev = temp;
			c++;
		}
	}

	public static void del_beg() {
		head = head.next;
		head.prev = null;
		c--;
	}

	public static void del_end() {
		tail = tail.prev;
		tail.next = null;
		c--;
	}

	public static void del_pos(int pos) {
		if (pos > c) {
			System.out.println("invalid position");
		} else {
			node temp = head;
			int i = 1;
			while (i != pos) {
				temp = temp.next;
				i++;
			}
			temp.next = temp.next.next;
			temp.next.prev = temp;
			c--;
		}
	}

	public static void print() {
		node temp = head;
		while (temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.next;
		}
		System.out.println("\n" + c);
	}
}

public class Doubly_Linked_List extends methods {
	public static void main(String args[]) {
		end(999);
		beg(5);
		beg(6);
		beg(2);
		beg(9);
		beg(8);
		print();
		end(90);
		print();
		pos(11, 3);
		pos(11, 20);
		print();
		del_beg();
		print();
		del_end();
		print();
		del_pos(3);
		print();
		beg(27);
		end(78);
		pos(555, 3);
		print();
	}
}