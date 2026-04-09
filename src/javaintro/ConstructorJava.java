package javaintro;

public class ConstructorJava {
	
	/*
	 * 1) Constructor name is same like class name
	 * 2) Constructor not return any type
	 * 3) Two Types of Constructor - Parameterize and Non-Parameterize
	 * 4) It call automatically when create object
	 */
	
	int a;
	int b;
	
	ConstructorJava() // Non-Parameterize
	{
		a=10;
		b=20;
		System.out.println(" a value = "+a);
		System.out.println(" b value = "+b);
		
	}
	
	ConstructorJava(int x,int y) // Parameterize
	{
		a=x;
		b=y;
		System.out.println(" a value = "+x);
		System.out.println(" b value = "+y);
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConstructorJava obj= new ConstructorJava();
		ConstructorJava obj2=new ConstructorJava(5,25);
		

	} // end main()

} // end class ConstructorJava

