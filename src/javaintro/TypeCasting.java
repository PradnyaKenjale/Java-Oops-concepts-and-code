package javaintro;

public class TypeCasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int x=10;
		//implicit type casting
		int i=15;
	    long y=x;
	    float f=x;
	    
	    System.out.println("Int value :"+x);
	    System.out.println("Long value :"+y);
	    System.out.println("Float value :"+f);
	    
	    //explicit type casting
	    
	    int xx=55;
	    byte bb=98;
	    float ff=46.8f;
	    char ch='A';
	    
	    byte citb=(byte)xx;
	    System.out.println("Byte value :"+citb);
	    
	    char chh=(char)bb;
	    System.out.println("Char value :"+chh);
	    
	    //float to int
	    int vv=(int)ff;
	    System.out.println("Int value :"+vv);
	    
	    
	}

}
