package Day7;
import java.util.*;
public class DequeStacks {
    public static void main(String[] args) {
    	Deque<Integer> stck = new ArrayDeque<>();
    	stck.push(10);
    	stck.push(20);
    	stck.push(30);
    	stck.push(40);
    	System.out.println("Top: " + stck.peek()); 
        System.out.println("Popped: " + stck.pop()); 
        System.out.println("Popped: " + stck.pop()); 
        System.out.println("Is empty: " + stck.isEmpty());
    }
}