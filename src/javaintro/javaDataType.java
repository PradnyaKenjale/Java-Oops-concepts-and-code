package javaintro;

/**
 * 
 */

public class javaDataType {

	/**
	 * 1)Primitive Type
	 * byte,short,int,long,char,boolean,float,double
	 * Integer : byte(1byte-8bit ## -128 to 127)
	 *           short(2byte-16bit ## -32768 to 32767)
	 *           int(4byte-32bit ## -2147483648 to 2147483647)
	 *           long(8byte-64bit ## -9223372036854775808 to 9223372036854775807
	 *           
	 * Floting Point : float(4byte-32bit ##)
	 *                 double(8byte-64bit )
	 * 
	 * Character :char(2byte-16bit ## 0 to 65535 )
	 * Boolean : boolean(true/false)
	 *                 
	 * 2)Non-Primitive Type
	 * String
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		byte b=55;
		short s=2689;
		int i=45698;
		long l=45789657;
		
		float ff=468.4f;
		double dd=7896.54686;
		
		char ch='$';
		
		boolean bool=true;
		
		String str="Java";
		System.out.println(str.charAt(0));
		
		System.out.println("Value of String type variable="+str);
		
		
		System.out.println("Value of byte type variable="+b);
		System.out.println("Value of short type variable="+s);
		System.out.println("Value of int type variable="+i);
		System.out.println("Value of long type variable="+l);
		
		
		
		System.out.println("Value of float type variable="+ff);
		System.out.println("Value of double type variable="+dd);
		
		
		System.out.println("Value of char type variable="+ch);
		
		System.out.println("Value of boolean type variable="+bool);
		
		
		
		System.out.println("Byte Size = "+Byte.SIZE+"bit"+" Byte MaxValue = "+Byte.MAX_VALUE+" Byte MinValue = "+Byte.MIN_VALUE);
		System.out.println("Short Size = "+Short.SIZE+"bit"+" Short MaxValue = "+Short.MAX_VALUE+" Short MinValue = "+Short.MIN_VALUE);
		System.out.println("Integer Size = "+Integer.SIZE+"bit"+" Integer MaxValue = "+Integer.MAX_VALUE+" Integer MinValue = "+Integer.MIN_VALUE);
		System.out.println("Long Size = "+Long.SIZE+"bit"+" Long MaxValue = "+Long.MAX_VALUE+" Long MinValue = "+Long.MIN_VALUE);
		
		System.out.println("Float Size = "+Float.SIZE+"bit"+" Float MaxValue = "+Float.MAX_VALUE+" Float MinValue = "+Float.MIN_VALUE);
		System.out.println("Double Size = "+Double.SIZE+"bit"+" Double MaxValue = "+Double.MAX_VALUE+" Double MinValue = "+Double.MIN_VALUE);
		
		System.out.println("Character Size = "+Character.SIZE+"bit"+" Character MaxValue = "+Character.MAX_VALUE+" Character MinValue = "+Character.MIN_VALUE);
		
		
		
		
		
		

	} //end main()

}// class end

