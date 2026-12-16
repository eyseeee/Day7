package Day7;
import java.util.*;
public class StrRevStack {
	static String reverse(String text) {
		Stack<Character> s = new Stack<>();
		for(char c:text.toCharArray()) s.push(c);
		StringBuilder sb = new StringBuilder();
		while(!s.isEmpty()) sb.append(s.pop());
		return sb.toString();
	}
    public static void main(String[] args) {
    	System.out.println(reverse("hello"));
    	//reverse using standard method
    	String s = "Hello";
    	char[] a = s.toCharArray();
    	for(int i=a.length-1;i>=0;i--) {
    		System.out.print(a[i]);
    	}
    	System.out.println();
    }
}
