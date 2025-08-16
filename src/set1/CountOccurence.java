package set1;

public class CountOccurence {
	public static void main(String args[]) {
		
		String str ="I am Java developer and I am proud of it";

        String[] a = str.split(" ");
       String[] dup ={};
       
    int count=1;
    
   for(int i=0;i<a.length;i++) {
	 int j =0;
	  if( !dup.equals(a[i])) {
		  
		  dup[j]=a[i];
		  j++;
		  
	  }
	  count++;
	  
	  
	
	  
	  
		   
	   }
   
		
	}
}
