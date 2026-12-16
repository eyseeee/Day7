package Day7;
import java.util.*;
public class calcpoints {
    static int calPoints(String[] ops) {
    	// C = pop, D = double and push, + = add and push
    	Stack<Integer> s = new Stack<>();
    	for(String op:ops) {
    		System.out.println("op:"+op);
    		if(op.equals("C")) s.pop();
    		else if(op.equals("D")) s.push(2*s.peek());
    		else if(op.equals("+")) {
    			int last = s.pop();
    			int sum = last + s.peek();
    			s.push(last);
    			s.push(sum);
    			System.out.println("Last is: "+last);
    			System.out.println("Sum is: "+sum);
    		}
    		else {
    			s.push(Integer.parseInt(op));
    		}
    		System.out.println("---------------------------------");
    		System.out.println("stack ="+s);
    		System.out.println("op was:"+op);
    	}
    	System.out.println("---------------------------------");
    	int sum = 0;
    	for(int a:s) {
    		sum += a;
    	}
    	return sum;
    }
    public static void main(String[] args) {
    	String[] s = {"5","2","C","D","+"};
    	int sum = calPoints(s);
    	System.out.println("Points amount to:"+sum);
    }
}
