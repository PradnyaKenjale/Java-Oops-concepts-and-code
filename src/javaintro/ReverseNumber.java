package javaintro;
import java.util.Scanner;
public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int rem=0;
        Scanner obj=new Scanner(System.in);
        
        System.out.println("Enter a number : ");
        int n=obj.nextInt();
        while(n>0)
        {
        	rem=n%10+rem*10;
        	n=n/10;
        }
        
        System.out.println("Reverse Number : "+rem);
        
        
	}

}
