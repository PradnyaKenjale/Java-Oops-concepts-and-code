package javaintro;
import java.util.Scanner;
public class FibonacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
        int i,f=0,s=1,t;
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter number : ");
        int n=obj.nextInt();
        
        for(i=1;i<=n;i++)
        {
        	t=f+s;
        	System.out.print("\t"+t);
        	f=s;
        	s=t;
        }
        
        
	}

}
