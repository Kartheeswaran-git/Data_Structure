package linear;

class cnode {
	int data;
	cnode next;
	cnode prev;

	public cnode(int data)
		{
			this.data=data;
		}
}

class cmethods {
	static cnode head = null;
	static cnode tail = null;
	static int c = 0;

	public static void cbeg(int data) {
		cnode newnode=new cnode(data);
		if(head==null) {
			head=newnode;
			tail=newnode;
			c++;
		}
		else {
			newnode.next=head;
			head.prev=newnode;
			head=newnode;
			c++;
		}
	}
	public static void cend(int data) {
		cnode newnode=new cnode(data);
		if(head==null) {
			cbeg(data);
		}
		else {
			tail.next=newnode;
			newnode.prev=tail;
			tail=newnode;
			c++;
		}
	}
	public static void cpos(int data,int pos) {
		cnode newnode=new cnode(data);
		cnode temp=head;
		for(int i=0;i<pos;i++)
			temp=temp.next;
		newnode.next=temp.next;
		temp.next=newnode;
		c++;
	}
	public static void cele(int ele)
	{
		cnode temp=head;
		while(temp!=null)
		{
			if(temp.data==ele)
			{
				temp=temp.prev;
				temp.next.next=temp.next.next.next;
				c--;
				break;
			}
			temp=temp.next;
		}
	}

	public static void cprint() {
		cnode temp = head;
		do {
			System.out.print(temp.data + " ");
			temp = temp.next;
		} while (temp != null);
		System.out.println("\ncount: "+c);
	}
}

public class Circular extends cmethods{
	public static void main (String args[])
	{
		cbeg(10);
		cbeg(11);
		cbeg(12);
		cprint();
		cend(20);
		cend(21);
		cprint();
		cpos(30,2);
		cpos(31,1);
		cprint();
		cele(10);
		cprint();
	}

}
