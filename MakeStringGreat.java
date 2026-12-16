package Day7;
import java.util.*;
public class MakeStringGreat {
	    static public String makeGood(String s) {
	        Stack<Character> st = new Stack<>();
	        for(char c:s.toCharArray()){
	            if(!st.isEmpty()&&Math.abs(st.peek()-c)==32){
	                st.pop();
	            }
	            else{
	                st.push(c);
	            }
	        }
	        StringBuilder res = new StringBuilder();
	        for(char ch:st){
	            res.append(ch);
	        }
	        return res.toString();
	    }
	    public static void main(String[] args) {
	    	String s = "leeeEtcode";
	    	System.out.println("String is: "+s);
	    	String res = makeGood(s);
	    	System.out.println("Great string is: "+res);
	    }
}

