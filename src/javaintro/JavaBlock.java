/**
 * 
 */
package javaintro;

/**
 *@param args
 * 
 * 1)Static Block
 * 2)Instance Block
 *
 */
public class JavaBlock {

	static {System.out.println("Its First Static Block..."); }
	
	{System.out.println("Its First Instance Block..."); }
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Its Main Method Block...");
		
		
		JavaBlock obj=new JavaBlock();
		

	} // end main()
	
	
	
	static {System.out.println("Its  Static Block... define after main method");}

}// end class
