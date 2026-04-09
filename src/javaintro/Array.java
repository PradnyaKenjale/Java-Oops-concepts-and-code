package javaintro;

public class Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//declare array
		int[] anArray; //int anArray[] 
		byte arrayByte[];
		short arrayShort[];
		long arrayLong[];
		float arrayFloat[];
		double arrayDouble[];
		String arrayString[];
		
		//allocate memory
		anArray=new int[10]; //if we skip then compiler gives error
		
		//initialize array elements
		anArray[0]=100;
		anArray[1]=200;
		anArray[2]=300;
		anArray[3]=400;
		anArray[4]=500;
		anArray[5]=600;
		anArray[6]=700;
		anArray[7]=800;
		anArray[8]=900;
		anArray[9]=1000;
		
		System.out.println("element of index no 0 "+anArray[0]);
		System.out.println("element of index no 1 "+anArray[1]);
		System.out.println("element of index no 2 "+anArray[2]);
		System.out.println("element of index no 3 "+anArray[3]);
		System.out.println("element of index no 4 "+anArray[4]);
		System.out.println("element of index no 5 "+anArray[5]);
		System.out.println("element of index no 6 "+anArray[6]);
		System.out.println("element of index no 7 "+anArray[7]);
		System.out.println("element of index no 8 "+anArray[8]);
		System.out.println("element of index no 9 "+anArray[9]);
		
		//alternative ways to create and initialize array
		
		int[] arrayA= {100,200,300,400,500};
		System.out.println("length of an array A is : "+arrayA.length);
		System.out.println("length of an array A is : "+anArray.length);
				
		

	}

}
