package Day7;

public class StackLL {
    static class Node{
    	int data;
    	Node next;
    	Node(int data) {this.data = data;}
    }
    
    static Node top = null;
    static int count = 0;
    
    static void push(int x) {
    	Node n = new Node(x);
    	n.next = top;
    	top = n;
    	count++;
    }
    static void pop() {
    	if(top==null) {
    		System.out.println("Stack empty");
    		return;
    	}
    	System.out.println("Popped: "+top.data);
    	top = top.next;
    	count--;
    }
    static void peek() {
    	if(top==null) {
    		System.out.println("Stack empty");
    	}
    	else {
    	    System.out.println("Top: "+top.data);
    	}
    }
    
    static boolean isEmpty() {return top==null;}
    
    static int size() { return count;}
    
    static void display() {
    	if(top==null) {
    		System.out.println("Stack empty");
    	}
    	else {
    		while(top!=null) {
    			System.out.print(top.data+"  ");
    			top = top.next;
    		}
    	}
    }
    
    public static void main(String[] args) {
    	push(10);
    	push(20);
    	push(30);
    	pop();
    	peek(); 
    	System.out.println(isEmpty());
    	System.out.println(size()); display();
    }
}
