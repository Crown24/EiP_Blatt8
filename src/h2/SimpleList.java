package h2;

public class SimpleList {

	public Node head;
	
	public SimpleList()
	{
		this.head = new Node(Integer.MIN_VALUE);
	}
	
	public Node getFirst()
	{

		
		return this.head.next;
	}
	
	public Node getLast()
	{
		if(this.head.next == null)
		{
			return null;
		}
		
		Node current = this.head.next;
		
		while(current.next != null)
		{
			
			current = current.next;
		}
		return current;
	}
	
	public void append(int newValue)
	{
		Node newNode = new Node(newValue);
		
		Node current = this.head;
		
		while(current.next != null)
		{
			current = current.next;
		}
		
		current.next = newNode;
	}
	
	public Node findFirst(int value)
	{
		Node current = this.head.next;		//Zuerst bei head.next starten, erster Datenknoten
		
		while(current != null)
		{
			if(current.value == value)
			{
				return current;
			}
			
			current = current.next;
		}
		return null;
	}
	
	public boolean insertAfter(int preValue, int newValue)
	{
		Node current = this.head.next;
		
		while(current != null)
		{
			if(current.value == preValue)
			{
				Node newNode = new Node(newValue);
				newNode.next = current.next;		//newValue zeigt auf altes folgendes Value N->C
				current.next = newNode;			//preValue zeigt auf neues B->N->C
				
				return true;
			}
			
			current = current.next;
		}
		
		return false;
	}
	
	public boolean delete(int value)
	{
		Node current = this.head.next;
		Node prev = this.head;
		
		while(current != null)
		{
			if(current.value == value)
			{
				prev.next = current.next;
				return true;
			}
			
			prev = current;
			current = current.next;
		}
		return false;
	}
	
}
