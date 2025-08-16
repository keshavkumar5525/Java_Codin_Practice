package set1;

public class SwapTwoStringWithoutUsingThirdVariable {
	 public static void main(String[] args) {
	        //swap two strings without using third variable
	        String str1 = "Hello"; 
	        String str2 = "World"; 
	       swap(str1,str2);
	     
	       
	    }
	   static void swap(String a, String b){
	        a = a+b;
	        b = a.substring(0,a.length()-b.length());
	        a = a.substring(b.length(),a.length());
	        System.out.print("Swapped String str1  " +a +" \n Swapped String str2 " +b);
	    }
}
