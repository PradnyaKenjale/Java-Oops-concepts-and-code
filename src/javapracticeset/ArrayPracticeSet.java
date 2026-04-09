package javapracticeset;

public class ArrayPracticeSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// 1.Sum of array elements
		
		/*
		
       float [] marks= {89.9f,78.98f,87.78f,98.79f,79.67f};
       
	   float sum=0;
	
	for(float number : marks)
	{
		sum=sum+number;
	}
	
	System.out.println("The sum of array elements : "+sum);
	
	
	
	//2.Given integer is present in an array or not
	
	float [] marks= {89.9f,78.98f,87.78f,98.79f,79.67f};
    
	float num=87.78f;
	
	boolean isInArray=false;
	
	   for(float element : marks)
	{
		if(num==element)
		{
			isInArray=true;
			break;
		}
	}
	if(isInArray)
	{
		System.out.println("The value is present in the array");
	}
	else
	{
		System.out.println("The value is not present in the array");
	}
	
	
		
	//3.Average marks
		
		float [] marks= {89.9f,78.98f,87.78f,98.79f,79.67f};
	       
		   float sum=0;
		
		for(float number : marks)
		{
			sum=sum+number;
		}
		
		System.out.println("The value of average marks is : "+sum/marks.length);
		
		
		
		//Sum of 2X3 dimentional array
		
		int[][] mat1= {{1,2,3},
		               {4,5,6}};
		int[][] mat2= {{2,6,13},
	                  {3,7,1}};
		int[][] result={{0,0,0},
                      {0,0,0}};
		
		for(int i=0;i<mat1.length;i++)
		{
			for(int j=0;j<mat1[i].length;j++)
			{
				result[i][j]= mat1[i][j]+mat2[i][j];
				System.out.print(result[i][j]+" ");
			}
			System.out.println("");
		}
		
		
		
		//5.Reverse array
		
		int [] arr= {1,2,3,4,5,6};
		int l=arr.length;
		int n=Math.floorDiv(l,2);
		int temp;
		for(int i=0;i<n;i++)
		{
			temp=arr[i];
			arr[i]=arr[l-1-i];
			arr[l-1-i]=temp;
		}
		
		for(int element : arr)
		{
			System.out.print(element + " ");
		}
		
		
		//6.Maximum element in array
		
		int [] arr= {1,2,3,4,5,6};
		//int max = Integer.MIN_VALUE;
		int max=0;
		for(int e : arr)
		{
			if(e>max)
			{
				max=e;
			}
		}
		System.out.print("The maximum value of the element is : "+max);
		
		*/
		
		//7.Sorted array or not
		
		int [] arr= {1,2,3,4,5,6};
		boolean isSorted=true;
		for(int i=0;i<arr.length-1;i++)
		{
			if(arr[i]>arr[i+1])
			{
				isSorted=false;
				break;
			}
		}
		if(isSorted)
		{
			System.out.println("The array is sorted");
		}
		else
		{
			System.out.println("The array is not sorted");
		}
		
		
		
	

}
}
