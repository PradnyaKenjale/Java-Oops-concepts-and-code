package javaintro;
import java.util.Scanner;

public class MatrixMultiplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int[][] A;
//		int[][] B;
//		
//      A=new int[2][2];
//      B=new int[2][2];

//		int i,j;
//		int a[][]=new int [3][3];
//		int b[][]=new int [3][3];
		
		int i,j,k,sum;
		Scanner obj = new Scanner(System.in);
		
		 
		int A[][] = new int[3][3]; 
		int B[][] = new int[3][3]; 
		int C[][] = new int[3][3];
		 
		System.out.println("Enter the elements of matrix A");
		 
		for ( i= 0 ; i < 3 ; i++ )
		{ 
		 
		       for ( j= 0 ; j < 3 ;j++ )
		       {
		
		       A[i][j] = obj.nextInt();
		       
		       }
		 
		}
		System.out.println("Enter the elements of matrix B");
		 
		for ( i= 0 ; i < 3 ; i++ )
		{ 
		 
		      for ( j= 0 ; j < 3 ;j++ )
		      {
		    	  B[i][j] = obj.nextInt();
		      }
		      
		 }
		 
		System.out.println("\n\noutput matrix:-");
		for ( i= 0 ; i < 3 ; i++ )
		{
		      for ( j= 0 ; j <3 ;j++)
		      {
		          sum=0;
		          for ( k= 0 ; k <3 ;k++ )
		           {
		            sum +=A[i][k]*B[k][j] ;
		 
		           }
		          C[i][j]=sum;
		      }
		}
		for ( i= 0 ; i < 3; i++ )
		{
		         for ( j=0 ; j < 3 ;j++ )
		         {
		         System.out.print(C[i][j]+" ");
		 
		         
		         }
		         System.out.println();
		}

	}
}

