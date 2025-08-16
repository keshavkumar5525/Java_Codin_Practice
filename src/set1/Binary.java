package set1;

public class Binary {

	
	public static void main(String[] args) {
		
			
    long res= revNum(12);
//    long ans = ans(res);
     System.out.println(res);
			 

		
	}
	 public static long revNum(long n){
		  long Bits=0;
		  long revBits=0;
		  int i=0;
		   while(n>0){
			  long bit =n&1;
			   Bits= (long)(bit*(Math.pow(10, i))+ Bits);
			   n=n>>1;
			   i++;

		   }
		   while( Bits>0){
			   int j=0;
			   long num = Bits%10;
			   revBits+= (long) (num*(Math.pow(10, j)));
			   Bits= Bits/10;
			   j++;

		   }
		   return revBits;

		   
		   
		   
	   }

	   public static long ans(long n) {
			long num=0;
			long i=0;
			while(n>0) {
				num = (long) ((Math.pow(2, i))+num);
				n=n/10;
				i++;
			}
			return num;
			
		}

}
