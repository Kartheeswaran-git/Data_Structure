package linear;
class snode {
	int data;

	public snode(int data)
		{
			this.data=data;
		}
}
public class Stack {
	static snode top;
	static int count =-1;
	
	public static void push(int data)
	{
		snode node=new snode(data);
		if(top==null)
		{
			top=node;
			return;
		}
		else {
			top.next=node;
			top=node;
		}
	}
			
			
}
