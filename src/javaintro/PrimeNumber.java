package javaintro;
import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int i;
        i=2;
        
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n=obj.nextInt();
        while(i<n)
        {
        	if(n%2==0)
        	{
        		System.out.println("Not Prime number");
        		break;
        	}
        	i++;
        }
        if(i==n)
        {
        	System.out.println("Prime Number");
        }
        
        
	}

}
