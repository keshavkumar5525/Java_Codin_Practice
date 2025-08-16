package set1;
import java.util.*;
public class FindDuplicatesInAString {

	    public static void main(String[] args) {
	        //Find dupilcates in a String
	         String str = "programming";
	         HashMap<Character, Integer> hs = new HashMap<>();
	         for(Character a:str.toCharArray()){
	             hs.put(a, hs.getOrDefault(a,0) +1);
	         }
	         for(Map.Entry<Character, Integer> e : hs.entrySet()){
	             if(e.getValue()>1){
	                  System.out.println(e.getKey() + " occurs " + e.getValue() + " times");
	             }
	         }
	    }
	}


