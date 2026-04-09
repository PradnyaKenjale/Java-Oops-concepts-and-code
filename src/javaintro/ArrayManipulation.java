package javaintro;

import java.util.Arrays;

public class ArrayManipulation {
	
	String[] arrStr= {"jan","feb","mar","apr","may","june"};
	int[] arrInt1=  {22,55,47,98,2,78};
	int arrInt2[]= {33,43,67,31,3,6,7};
	int arrInt3[]= {33,43,67,31,3,6,7};
	
	
	void asListArrys()
	{
		// convert string array to list using asList
		System.out.println("Original String "+Arrays.toString(arrStr));
		System.out.println(Arrays.asList(arrStr));
		
	}
	
	
	int binaryFind( int x[])
	{
		int key=x[5];
		System.out.println("key = "+x[2]);
		System.out.println("Length = "+x.length);
		
		// call binarySearch method
		return Arrays.binarySearch(x,key);
		
	}
	
	
	boolean equalsArray(int[] a,int[] b)
	{
		boolean x=Arrays.equals(a, b);
		
		
		return x;
	}
	
	
	void fillArray(int[] x,int y)
	{
		System.out.println(" Orignial Array "+Arrays.toString(x));
		
		Arrays.fill(x,y);
		System.out.println("Array after apply fill : "+Arrays.toString(x));
		
	}
	
	
	void sortArray(int x[])
	{
		System.out.println(" Orignial Array "+Arrays.toString(x));
		Arrays.sort(x);
		
		System.out.println("After Sort array : "+Arrays.toString(x));
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		String[] str= {"Jan","Feb","MAr","Apr","May"};
		
		String[] str2=java.util.Arrays.copyOfRange(str, 0, 4);//n-1
		
		for(String i:str2)
		{
			System.out.println("String str2 = "+i);
		}
		
		//toString
		
		System.out.println("String= "+java.util.Arrays.toString(str2));
		
		
		
		
		ArrayManipulation obj = new ArrayManipulation();
		
		// method call
		
		obj.asListArrys();
		
		System.out.println("Original Array : "+Arrays.toString(obj.arrInt2));
		int z=obj.binaryFind(obj.arrInt1);
		System.out.println("Key "+obj.arrInt2[5]+" found at index "+z);
		
		// arrInt1=  {22,55,47,98,2};
		System.out.println("Access last index element of arrInt2 "+obj.arrInt2[5]);
		
		boolean x = obj.equalsArray(obj.arrInt2, obj.arrInt3);
		if(x)
		{
			System.out.println("equals method return "+x+" both array are equal");
		}
		else {
			System.out.println("equals method return "+x+" both array are not-equal");
			
			
					
		}
		
		// int arrInt3[]= {33,43,67,31,3,6,7};
		obj.fillArray(obj.arrInt3,11);
		
		//arrInt1=  {22,55,47,98,2,78};
		obj.sortArray(obj.arrInt1);
		

	}// end main()

}//end ArrayManipulation
