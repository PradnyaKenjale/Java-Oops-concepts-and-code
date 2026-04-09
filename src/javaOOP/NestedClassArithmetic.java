package javaOOP;
public class NestedClassArithmetic {

	
	class Addition{
		int a;
		int b;
		int c;
		int addition(int a,int b) {
			
			this.a = a;
			this.b = b;
			this.c = a+b;
			System.out.println("Addition: "+c);
			return c;
		}
		
		class Subtraction{
			
			int a;
			int b;
			int c;
			int subtraction(int a,int b) {
				
				this.a = a;
				this.b = b;
				this.c = a-b;
				System.out.println("Subtraction: "+c);
				return c;
			}
			int AdditionClass()
			{	Addition obj1 = new Addition();
				int z=obj1.addition(20,10); // Access OuterClass Method
				return z;
				
			}

			class Multiplication{
				
				int a;
				int b;
				int c;
				int multiplication(int a,int b) {
					
					this.a = a;
					this.b = b;
					this.c = a*b;
					System.out.println("Multiplication: "+c);
					return c;
				}
				int SubtractionClass()
				{	Subtraction obj2 = new Subtraction();
					int z=obj2.subtraction(20,10); // Access OuterClass Method
					return z;
					
				}
				class Division{
					
					int a;
					int b;
					int c;
					int division(int a,int b) {
						
						this.a = a;
						this.b = b;
						this.c = a/b;
						System.out.println("Division: "+c);
						return c;
					}
					int MultiplicationClass()
					{	Multiplication obj3 = new Multiplication();
						int z=obj3.multiplication(10,20); // Access OuterClass Method
						return z;
						
					}
					int DivisionClass()
					{	Division obj4 = new Division();
						int z=division(100,20); // Access OuterClass Method
						return z;
						
					}
					
				}
			}
		}
	}
		
	public static void main(String[] args) {

		NestedClassArithmetic obj = new NestedClassArithmetic();
		
		NestedClassArithmetic.Addition add = obj.new Addition();
		
		NestedClassArithmetic.Addition.Subtraction sub = add.new Subtraction();
		sub.AdditionClass();
		
		NestedClassArithmetic.Addition.Subtraction.Multiplication mul = sub.new Multiplication();
		mul.SubtractionClass();
		
		NestedClassArithmetic.Addition.Subtraction.Multiplication.Division div = mul.new Division();
		div.MultiplicationClass();
		div.DivisionClass();
		
		
	}

}
