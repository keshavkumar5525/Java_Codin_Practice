package set1;

public class mostwater {
	public static void main(String args[]) {
		int height []= {1,8,6,2,5,4,8,3,7};
	int res= maxArea(height);
	System.out.println(res);
	
	}
	static int maxArea(int[] height) {
	       int max =0;
	       int i=0;
	       int n= height.length;
	       int j= height.length-1;
	       int width = j-i;
	       int area=0;
	       while(i<j){
	    	  
		    
		     if(height[i]<height[j]){

		           area = width*height[i];
		           i++;
		          
		        
		      }
		      else if(height[i]>height[j]){
		          area = width*height[j];
		          j--;
		         
		          
		      }
		      else {
		    	  i++;
		    	  j--;
		      }
	       
	         if(area>max){
	            max= area;
	            
	           

	         }
	       } 
	       return max;
	    }
	   
	}


