package set1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
public class GCD{
	public static void main(String args[]) {
		int N =36;
   List<Integer> ans = printDivisors(N);
   for(int i:ans) {
	   System.out.print(i +",");
	   
   }
}
	 public static List< Integer > printDivisors(int n) {
	        // Write your code here
	       
		 List<Integer> ans = divisor(n);
	     Collections.sort(ans);
	     return ans;
		}
   public static List<Integer> divisor(int N) {
	int num=1;
	
	List<Integer> arr = new ArrayList<>();
	
	while(num*num<=(N)) {
		
		if(N%num==0 ) {
			arr.add(num);
			
			}
		if((N%num==0 && N/num!=num)) {
			arr.add(N/num);
		}
		
//		
		 
		num++;
		
	}
	return arr;
	
	 
	}
}