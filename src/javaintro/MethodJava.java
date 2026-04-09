package javaintro;

public class MethodJava {
	
	
	/*
	  return-type methodName(Parameter-list)
	  {
	  
	  }
	  
	  
	 */
	
// instance method
	
	// method with return type and without Parameter
	int addMath()
	{
		return 10+25;
	}
	
	// method with return type and with Parameter
	float subMath(int a,int b)
	{
		return a-b;
	}
	
	
	//method without return type and without Parameter
	void divMath()
	{
		float z=5/2;
		System.out.println(" 5/ 2 = "+z);
		
	}
	
// static method
	
	// static method with return type and without Parameter
	
	static int addMathStatic()
	{
		return 10+25;
	}
	
	// static method with return type and with Parameter
		static float subMathStatic(int a,int b)
		{
			return a-b;
		}
		
		//static method without return type and without Parameter
		static void divMathStatic()
		{
			float z=5/2;
			System.out.println(" 5/ 2 = "+z);
			
		}	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodJava obj=new MethodJava();
		
		int result=obj.addMath();
		
		System.out.println("Result addMath() "+result);
		
		float z=obj.subMath(result, 5);
		
		System.out.println(" result of subMath() "+z);
		
		obj.divMath();
		
		int r=obj.addMathStatic(); // static method call using object
		System.out.println("addMathStatic() result "+r);
		
		float f=subMathStatic(result,3); // static method call directly
		System.out.println("subMathStatic(result,3) result "+f);
		
		MethodJava.divMathStatic(); // static method call using class name
		
int[] arr=obj.arithemeticOperation(result, r);
System.out.println("Addition = "+arr[0]);
System.out.println("Substraction = "+arr[1]);


Demo objDemo=obj.arithmeticMethod(result, r);
System.out.println("Multiplication = "+objDemo.a);
System.out.println("Division = "+objDemo.b);
System.out.println("Addition = "+objDemo.c);
		
		
	}// end main()
	
	
// return multiple values using array	
	int[] arithemeticOperation(int a,int b) {
		
		int s[]=new int[2];
		s[0]=a+b;
		s[1]=a-b;
		return s;
	} // end arithemeticOperation(int a,int b)
	
// method with return type-object and with Parameter	
	
	Demo arithmeticMethod(int x,int y)
	{
		return new Demo(x*y,(double)x/y,(x+y));
		
	} // end arithmeticMethod(int x,int y)
	

} // end class MethodJava


class Demo
{
	int a;
	double b;
	int c;
	
	Demo(int x,double y,int z)
	{
		a=x;
		b=y;
		c=z;
	}
	
	
	
	
} // end class Demo


























