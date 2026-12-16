package Day7;
import java.util.*;
public class ArrayRevStack {
    public static void main(String[] args) {
    	int[] a = {1,2,3,4,5};
    	Stack<Integer> s = new Stack<>();
    	for(int i=0;i<a.length;i++) {
    		s.push(a[i]);
    	}
    	for(int i=0;i<a.length;i++) {
    		System.out.print(s.pop()+"  ");
    	}
    	System.out.println();
    }
}
