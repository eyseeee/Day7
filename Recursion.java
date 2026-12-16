package Day7;

public class Recursion {
    static int count = 1;
    //void recursion - runs while its true
    static void method(int n) {
    	System.out.println(count);
        count++;
        if(count<=n) {
        	method(n);
        }
    }
    //void recursion - 
    static void method1(int n) {
    	System.out.println(count);
        count++;
        method(n-1);
        if(count>n) {
        	return;
        }
    }
    //parameter recursion
    static int sumrec(int n) {
    	if(n==0) {
    		return 0;
    	}
    	else {
    		return n + sumrec (n-1);
    	}
    }
    public static void main(String[] args) {
    	method(10);
    	method1(10);
    	int sum = sumrec(10);
    	System.out.println(sum);
    }
}
