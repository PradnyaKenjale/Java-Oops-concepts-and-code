package javaintro;
import java.util.Scanner;

public class SwitchStatements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
		//calculate number of days in month
		
		Scanner objScan=new Scanner(System.in);
		System.out.println("Enter any one number in range 1 to 12");
		int month=objScan.nextInt();
		System.out.println("Enter any one year in 4 digit number");
		int year=objScan.nextInt();
		
		int numDays=0;
		
		switch(month)
		{
		case 1:case 3 :case 5:case 7: case 8 : case 10 : case 12 :
			numDays=31;
			break;
		case 4 : case 6 : case 9 : case 11 :
			numDays=30;
			break;
		case 2:
			if(year%4==0)
			{
				numDays=29;
			}
			else
			{
				numDays=28;
			}
			break;
		
		default : System.out.println("Invalid Month and Year...");
		
			
		}
		System.out.println("Number of Days in "+month+" of Year "+year+" = "+numDays);
		
		
		
	}

}
