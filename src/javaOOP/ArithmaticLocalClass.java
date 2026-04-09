package javaOOP;


public class ArithmaticLocalClass {

	int a;
	int b;
	
	void ArithmaticOperations() {
		class Local{
			int Addition(int a,int b) {
				int c = a + b;
				System.out.println("Addition: "+c);
				return c;
			}
			int Subtraction(int a,int b) {
				int c = a - b;
				System.out.println("Subtraction: "+c);
				return c;
			}
			int Multiplication(int a,int b) {
				int c = a * b;
				System.out.println("Multiplication: "+c);
				return c;
			}
			int Division(int a,int b) {
				int c = a / b;
				System.out.println("Division: "+c);
				return c;
			}
		}
		Local l = new Local();
		l.Addition(200, 500);
		l.Subtraction(1000, 600);
		l.Multiplication(25, 15);
		l.Division(7554, 124);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArithmaticLocalClass obj = new ArithmaticLocalClass();
		obj.ArithmaticOperations();
		
	}

}

