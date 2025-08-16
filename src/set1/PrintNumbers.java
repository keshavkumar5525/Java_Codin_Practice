package set1;

import java.util.BitSet;

//i)print numbers from 1 to 100 without using any numbers(like u can't use i=1 ;i<=100...)
//ii) print 1 to 100 without using any loops for/while/do-while
public class PrintNumbers {
	public static void main(String args[]) {
		//solution use concept that 'char'/'char'= 1
		//or askii value of 'a'=97,'b'=98....'d'=100
		// soln 

//		int one ='A'/'A';
//		for(int i =one;i<='d';i++) {
//			System.out.println(i);
		
//			soln ii
		
		//using recursive function or using Java stream
		
	//printNum(1);
		printNums(1,100);
		System.out.println();
		// qn 3- solve without using loop and recursion
		
		//using Bitset
			BitSet bs = new BitSet(100);
			 bs.set(1, 101);
			 System.out.println(bs);
		
	}
	
//	public static void printNum(int num) {
//		if(num<=100) {
//			System.out.println(num);
//			num++;
//			printNum(num); // this makes this function recursive, jb tk upper wala condn true rhega it will keep calling itself
//			
//		}
//}
	public static void printNums(int st, int end) {
		if(st<=end) {
			
			System.out.println(st);
			st++;
			printNums(st,end);
			
		}
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
