package com.kiran.practice;


public class LinkedListExample {
	Node head;
	public void addNode(int data) {
		Node newNode=new Node(data);
		
		if(head == null) {
			head= newNode;
			return ;
			 
		}
		Node temp=head;
		while(temp.next!=null) {
			temp=temp.next;
			
		}
		temp.next=newNode;
	}
	public void update(int oldData, int newData) {
	    Node temp = head;
	    while (temp != null) {
	        if (temp.data == oldData) {
	            temp.data = newData;
	            return;
	        }
	        temp = temp.next;
	    }
	}  
	public void reverse() {
		Node prev=null;
		Node current=head;
		Node next=null;
		
		while(current!=null) {
			next=current.next;
			current.next=prev;
			prev=current;
			current=next;
		}
		
		head=prev;
	}
	
	public void delete(int data) {
		
		if(head==null) return;
		
		if(head.data==data) {
			head=head.next;
			return;
		}
		Node temp =head;
		while(temp.next!=null && temp.next.data!=data) {
			temp=temp.next;
		}
		if(temp.next==null) return;
		
		temp.next=temp.next.next;
		
	}
	public void addFirst(int data) {
		Node newNode=new Node(data);
		newNode.next=head;	
		head=newNode;
	}
	public void printList() {
		Node temp=head;
		while(temp!=null)
		{
			System.out.print(temp.data + " ->");
			temp=temp.next;
		}
		System.out.println("null");
	}
	
	Node middle() {
	    Node slow = head;
	    Node fast = head;

	    while (fast != null && fast.next != null) {
	        slow = slow.next;
	        fast = fast.next.next;
	    }
	    return slow;
	}

	 
	public static void main(String[] args) {
		
		LinkedListExample list=new LinkedListExample();
		list.addNode(10);
		list.addNode(20);
		list.addNode(30);
		list.addNode(40); 
		list.printList();
		
		
		list.update(20,50);
		list.printList();
		list.addFirst(8);
		list.addFirst(9);
		list.printList();
		System.out.println(list.middle());
	}

}
