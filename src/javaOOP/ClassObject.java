package javaOOP;



public class ClassObject {
	
	/*
	 The instance variables and methods are known as class members.
	 
	 Object is instance of class ,while class is blueprint of an object.
	 
	 The new keyword which is used to allocate memory for object.
	 */
	
	int a=10; // Field
	
	void methodClass() // method
	{
		System.out.println("Variable Value is : "+a);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ClassObject obj=new ClassObject(); // create object of ClassObject
		
		obj.methodClass(); // Call method from ClassObject
		
		// InnerClass innerClassObj=new InnerClass(); // not able to create object of InnerClass directly
		
		OuterClass outerClassObj=new OuterClass(); // OuterClass Object
		
		int z= outerClassObj.addition(10, 20); // Call OuterClass Method
		
		outerClassObj.accessInnerClass(); // Call OuterClass Method which is access InnerClass Members
		
		OuterClass.InnerClass innerObject=outerClassObj.new InnerClass();  // create InnerClassObject
		int r=innerObject.accessOuterClass(); // using InnerClassObject call InnerClass Method or access InnerClass Fields
		
		
		
		
		
		
		AnonymousTest objAnonymousTest=new AnonymousTest();
		
		objAnonymousTest.method();
		
		
		
		LocalClassExmple localObj=new LocalClassExmple();
		
		localObj.validatePhoneNumber("8007915552","1234567"); // local class method call
		
		

	} // end main()

}// end ClassObject






/*
 * Nested Class
 * 
 * Nested Class enables you to logically group classes that are uses in only one place.
 * Its Increse the use of encapsulation and create more readable,maintainable code.
 *
 */


class OuterClass
{
	int a;
	int b;
	
	
	int addition(int a,int b)
	{
		this.a=a;
		this.b=b;
		// int z =accessOuterClass(); ## OuterClass can not directly access members of InnerClass
		return (a+b);
				
	} // end int addition(int a,int b)
	
	
	void accessInnerClass() //// Access InnerClass Members
	{
		InnerClass innerClassObj=new InnerClass(); 
		int z=innerClassObj.accessOuterClass();
		System.out.println("Access InnerClass Method... Result is : "+z);
	}
	
	
	class InnerClass
	{
		int accessOuterClass()
		{
			int z=addition(10,20); // Access OuterClass Method
			
			System.out.println("Access OuterClass Variable : "+a);
			return z;
			
		} //end accessOuterClass()
		
		
		class InnerInnerClass
		{
			
		}
		
	} // end InnerClass
	
	
} // end Outerclass





/* 
 * Anonymous Class enable you to make your code more concise.
 * A class without any name is called Anonymous Class.
 * An Anonymous class is an expression,the syntax of Anonymous class expression is like the invocation of constructor,except that there is class definition contained in a block of code.
 * Anonymous class expression consist :
   : new operator
   :The name of an interface to implement or a class to extend
   :Parentheses that contain the arguments to constructor,just like normal class instance creation expression.
   :A body which is class deceleration body,in body method decleration are allowed
  
 */

interface MathOperation
{
	void mathOperationType();
}

class AnonymousTest
{
	void method()
	{
		MathOperation mObj=new MathOperation() // Anonymous Class Create
				{
			
			public void mathOperationType()
			{
				System.out.println("Its Method from Anonymous Class ");
			}
		}; // end Anonymous Class
		
		mObj.mathOperationType();
		
	}
} // end AnonymousTest class



/* 
 * Local Class
 * You can define Local Class inside any block 
 * 
 */

class LocalClassExmple
{
	String regularExpression="[^0-9]";
	
	
	public void validatePhoneNumber(String phoneNumber1 , String phoneNumber2 )
	{
		final int numLength=10;
		
		
		
		class PhoneNumber // Local Class Start here
		{
			String formattedPhoneNumber=null;
			
			PhoneNumber(String phoneNumber)
			{
				String currentNumber=phoneNumber.replaceAll(regularExpression,"");
				if (currentNumber.length()==numLength)
				{
					formattedPhoneNumber=currentNumber;
				} // end if
				else {formattedPhoneNumber =null;}
			} // end Local Class constructor
			
			
			public String getNumber()
			{
				return formattedPhoneNumber;
			}// end getNumber()
			
			
			public void printOriginalNumber()
			{
				System.out.println("Original numbers are "+phoneNumber1+" and "+phoneNumber2);
			}// end printOriginalNumber()
			
			
		} // end Local Class i.e. PhoneNumber
		
		
		
		
		PhoneNumber mynum1=new PhoneNumber(phoneNumber1);
		PhoneNumber mynum2=new PhoneNumber(phoneNumber2);
		
		mynum1.printOriginalNumber();
		 
		if(mynum1.getNumber()==null)
		{
			System.out.println("My num1 is invalid...");
		}
		else {System.out.println("My num1 is Valid..."+ mynum1.getNumber());}
		
		
		
		if(mynum2.getNumber()==null)
		{
			System.out.println("My num2 is invalid...");
		}
		else {System.out.println("My num2 is Valid..."+ mynum2.getNumber());}
		
		
		
	} // end validatePhoneNumber()
	
}// end LocalClassExmple

