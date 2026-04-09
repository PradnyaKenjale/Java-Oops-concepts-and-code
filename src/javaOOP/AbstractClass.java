package javaOOP;

public class AbstractClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		AbstractExtendedClass obj2=new AbstractExtendedClass();
		
		obj2.abstractMethod();

	} // end main()

} // end AbstractClass


abstract class AbstractHere
{
	
	void method1()
	{
		System.out.println(" Its from Abstract class & its non-abstract method");
		
	}// end method1()
	
	abstract void abstractMethod();
	
	
} // end AbstractclasS


class AbstractExtendedClass extends AbstractHere
{
	void abstractMethod()
	{
		System.out.println("This method Abstract Implimented Method from AbstractExtendedClass ");
		AbstractExtendedClass obj=new AbstractExtendedClass();
		obj.method1();
		
	}
	
	
	
} // end AbstractExtendedClass




















