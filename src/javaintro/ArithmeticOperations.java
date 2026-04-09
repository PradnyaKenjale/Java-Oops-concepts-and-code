package javaintro;

import java.util.Arrays;


class justAClass
{
	int j=-1;
	int[] justClassArr= {0};
	justAClass(int m)
	{
		j=m;
	}
	
	justAClass(int [] arr)
	{
		justClassArr=arr;
	}
	
	//method returning array and parameter is array
	
	int[] getAndSortArray(int[] arr1)
	{
	  Arrays.sort(arr1);
	  return arr1;
	}
	
	//method returning object and parameter is object
	
	justAClass Object_Object(justAClass j1)
	{
		return new justAClass(j1.j);
	}
	
	//method returning object and parameter is array
	
	justAClass Object_Array(int[] arr,int key)
	{
		return new justAClass(arr[key]);
	}
	
	//method returning array and parameter is object
	
	int [] ReturnArrayOfObject(justAClass obj)
	{
		return obj.justClassArr;
	}
	
}


public class ArithmeticOperations {
	public static void main(String[] args) {
		
		//Array_Array
		justAClass j1=new justAClass(15);
		int [] arr22 = {10,2,4,6,8,3,4,0};
		int [] arr26 = j1.getAndSortArray(arr22);
		System.out.print("it sent the Array Sorted : ");
		
		for(int a : arr26)
		{
			System.out.print(a +" ");
		}
	    System.out.println();
	    
	    //Object_Object
	    justAClass obj2 =new justAClass(15);
	    justAClass obj3 =obj2.Object_Object(obj2);
	    System.out.println(obj3.j+":obj3's i is copied from obj2's i :"+obj2.j);
	    
	    //Object_Array
	    justAClass obj4 =new justAClass(155);
	    int [] arr44 = {15,44,85,30,45,77,12};
	    justAClass obj45 = obj4.Object_Array(arr44, 4);
	    
	    
	    System.out.println(obj45.j+" It is returning Object with Array Parameter which is in key");
	    
	    //Array_Object
	    
	    int [] ObjArr = {15,10,14,3,4,0,52,22,4};
	    justAClass jj =new justAClass(ObjArr);
	    int [] retArr = jj.ReturnArrayOfObject(jj);
	    if(Arrays.equals(ObjArr,retArr))
	    {
	    	System.out.println("The Method Returned The same array used to Initialize");
	    	
	    }
	    
	    
}//end main  
	

}//end class

	


