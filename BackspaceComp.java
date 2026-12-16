package Day7;
import java.util.*;
public class BackspaceComp {
	 static private String comp(String s){
	        Stack<Character> st = new Stack<>();
	        for(char c:s.toCharArray()){
	            if(c=='#'){
	                if(st.isEmpty()){
	                    continue;
	                }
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
	    static public boolean backspaceCompare(String s, String t) {
	        String a = comp(s);
	        String b = comp(t);
	        return a.equals(b);
	    }
	    public static void main(String[] args) {
	    	String s = "ab#c";
	    	String t = "ad#c";
	    	boolean ans = backspaceCompare(s,t);
	    	System.out.println("Comparison:"+ans);
	    }
}

