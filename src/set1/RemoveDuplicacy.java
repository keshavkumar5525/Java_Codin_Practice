package set1;

import java.util.HashSet;

public class RemoveDuplicacy {
	public static void main(String args[]) {
		String s = "MADAM";
		String [] a = s.split("");
//		String res = "";
//		for(int i =0;i<s.length();i++) {
//		String ch = ""+s.charAt(i);
//		if(res.contains(ch)) {
//			continue;
//			
//		}
//		else {
//			res+= ch;
//		}
//		
//		
//		}
//		System.out.println(res);
		
		//using HashSet
		
		HashSet<String> hs = new HashSet<>(); // but this only stores unique values, if we take string as Madam---
		//M & m will be taken as diff values
		for(int i=0;i<s.length();i++) {
			hs.add(a[i]);
		}
		for(String x: hs) {
			System.out.println(x);
			
		}
		
		
		
		
		
	}

}
