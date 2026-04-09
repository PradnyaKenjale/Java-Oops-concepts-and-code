package javaintro;

public class VariableTypes {
	
	/*
	 * Types of Variable
	 * 
	 * 1)Instance Variable / Non-Static Variable
	 * 2)Static Variable / Class Variable
	 * 3)Local Variable
	 * 
	 */
	
// Synatx --> datatype variableName;
	
	int currentSpeed=45; //Instance Variable initialize
	int minSpeed;  //Instance Variable not-initialize
	
	
	static int privSpeed=20; //Static Variable
	
	
	
	void speed() // Instance Method
	{
		int a=10; // Local variable
		
		// Access Instance Variable in Instance Method
		
		System.out.println("Access Instance Variable inside Instance Method Directly::"+currentSpeed);
		
		
		VariableTypes obj1=new VariableTypes(); // create object
		
		
		System.out.println("Access Instance Variable inside Instance Method using object::"+obj1.currentSpeed);
		
		
		// Access Static Variable inside Instance Method
		
		
		System.out.println("Access Static Variable inside Instance Method Directly::"+privSpeed);
		
		System.out.println("Access Static Variable inside Instance Method using ClassName::"+VariableTypes.privSpeed);
		System.out.println("Access Static Variable inside Instance Method using object::"+obj1.privSpeed);
		
		
	}
	
	
	static void wheelRPM() // Static Method
	{
		int a=10; // Local variable
		// Access Static Variable inside Static Method
		
		System.out.println("Access Static Variable inside Static Method Directly::"+privSpeed);
		System.out.println("Access Static Variable inside Static Method using ClassName::"+VariableTypes.privSpeed);
		
		VariableTypes obj2=new VariableTypes(); //create object
		
		
		System.out.println("Access Static Variable inside Static Method using object::"+obj2.privSpeed);
		
		
		
		// Access Instance Variable in Static Method
		
			System.out.println("Access Instance Variable inside Static Method using object::"+obj2.currentSpeed);
			
			
		
	}
	
	
	
	
	public static void main(String ar[]) // Main Method
	{
		VariableTypes obj3=new VariableTypes();
		obj3.speed();
		wheelRPM();
		
		
	}
}
	
