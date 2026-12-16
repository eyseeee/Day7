package Day7;
import java.util.*;
public class AdjDuplicates {
    static String removeDuplicates(String text) {
    	Stack<Character> s = new Stack<>();
    	for(char c:text.toCharArray()) {
    		if(!s.isEmpty() && s.peek()==c) s.pop();
    		else {
    			s.push(c);
    		}
    	}
    	StringBuilder res = new StringBuilder();
    	for(char c:s) {
    		res.append(c);
    	}
    	return res.toString();
    }
    public static void main(String[] args) {
    	String s = "aabcabb";
    	String res = removeDuplicates(s);
    	System.out.println("Result is:"+res);
    }
}
