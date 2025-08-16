package set1;

class Main {
    public static void main(String[] args) {
       int arr [] = {1,2,3,5,8};
      reversed(arr);
      for(int n: arr) {
    	  System.out.print(n);
    	  
      }
       
      
  }
   public static void reversed(int Array[]) {
    	      for(int i=0;i<(Array.length)/2;i++){
        			 swap(Array,i,(Array.length-1)-i); 
        			 
        			 
        		 }
  }
   
   
   static void swap(int array[],int a, int b){
	  
	   int temp = array[a];
       array[a] = array[b];
       array[b] = temp;
      
       
   }
    
}