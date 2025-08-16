package set1;

public class PassNullArgumentsInJava {
	
	public static void main(String args[]) {
		
		//Pass null arguments with method overloading in java Strings and objects
		//both objects and Strings can have null values & Object is super class of String
		
		test(null);
		
	}
	public static void test(Object o) {
		System.out.println("Object");
		
		
	}
	public static void test(String s) {
		System.out.println("String");
		
	}

}
//it will give string bcz compiler takes string's null argument
// this doesn't work with StringBuffer or StringBuilder
