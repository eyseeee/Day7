package Day7;
import java.util.*;
public class ValidParantheses {
    static boolean checkValid(char[] p) {
    	Stack<Character> s = new Stack<>();
    	for(char ch:p) {
    		if(ch == '('||ch == '{'||ch == '[') {
    			s.push(ch);
    		}
    		else {
    			if(s.isEmpty()) return false;
    			char open = s.pop();
    			if(ch==')'&&open!='(') return false;
    			if(ch==']'&&open!='[') return false;
    			if(ch=='}'&&open!='{') return false;
    		}
    	}
    	return s.isEmpty();
    }
    public static void main(String[] args) {
    	char[] p = {'(','{','[',']','}',')'};
    	boolean a = checkValid(p);
    	System.out.println(a);
    }
}
