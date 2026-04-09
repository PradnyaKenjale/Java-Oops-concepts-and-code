package javaintro;

public class FinalJava {
	
	/*
	 * Final keyword is used to declare a field as final(means Constant - never change).
	 * It can be used with variable,method and class.
	 * Final filed must be initialize when it is declared.
	 * If we declared method as final then we can not overridden it.
	 * If we declared class as final then we can not inherit final class.
	 * 
	 */
	
// Final Variable
	final int a=10;
	
	
// Final Method
			final void getMsg()
			{
				System.out.println("This method is Final...");
			}	
			
			

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		FinalJava obj=new FinalJava();
		
		System.out.println(" Access final variable : "+obj.a);
		
		/*
		obj.a=20; // compiler error
		System.out.println(" Access final variable : "+obj.a);
		*/
		

	} // end main()

} // end class FinalJava


class FinalJavaExtended extends FinalJava{
	
    /*
	void getMsg() // declared method as final then we can not overridden it.
	{
		System.out.println("This method is Final Override...");
	}
	*/
	
	
} // end class FinalJavaExtended


// java.lang.String is final class, so we can not inherit String class.
final class FinalClass 
{
	
} //FinalClass

/*
 
class ExtendFinalClass extends FinalClass // declared class as final then we can not inherit final class.
{
	
}

*/




























