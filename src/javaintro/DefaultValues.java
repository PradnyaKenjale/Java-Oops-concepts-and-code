package javaintro;

/**
 * 
 */

public class DefaultValues {

	/**
	 * @param args
	 */
	byte b;
	short s;
	int i;
	long l;
	float ff;
	double dd;
	char ch;
	boolean bool;
	
	String str;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		DefaultValues obj=new DefaultValues();
		
//		int x;
//		x++;
//		System.out.println(x);
		
		System.out.println("Default value of byte = "+obj.b);
		System.out.println("Default value of short = "+obj.s);
		System.out.println("Default value of int  = "+obj.i);
		System.out.println("Default value of long = "+obj.l);
		System.out.println("Default value of float = "+obj.ff);
		System.out.println("Default value of double = "+obj.dd);
		System.out.println("Default value of char = "+obj.ch);
		System.out.println("Default value of boolean = "+obj.bool);
		
		
		System.out.println("Default value of String = "+obj.str);

	} // end method

} //end class

