package Day7;
import java.util.*;
public class DailyTemp {
	static public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] ans = new int[n];
        Stack<Integer> s = new Stack<>();
        for(int i=0;i<temperatures.length;i++){
            while(!s.isEmpty() && temperatures[s.peek()]<temperatures[i]){
                int j = s.pop();
                ans[j] = i-j;
            }
            s.push(i);
        }
        return ans;
    }
	public static void main(String[] args) {
		int[] temp = {73,74,75,71,69,72,76,73};
		int[] res = dailyTemperatures(temp);
		System.out.println(Arrays.toString(res));	
	}
}
