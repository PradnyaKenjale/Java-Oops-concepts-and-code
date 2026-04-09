package javaintro;

public class ControlStatement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		if(4<8)
		{
			System.out.println("Expression is True");
		}
		else
		{
			System.out.println("Expression is False");
		}
		
		//Example of if-then-else
		int testScore=89;
		char grade;
		if(testScore>90)
		{grade='A';}
		else if(testScore>=80)
		{grade='B';}
		else if(testScore>=70)
		{grade='C';}
		else
		{grade='D';}
		
		System.out.println("Grade= "+grade);
		
		//Switch Statements
		
		int month=3;
		String monthstring;
		
		switch(month)
		{
		case 1 : monthstring="Jan";
		         break;
		case 2 : monthstring="Feb";
                 break;
		case 3 : monthstring="Mar";
                 break;
		case 4 : monthstring="Apr";
                 break;
		case 5 : monthstring="May";
                 break;
		case 6 : monthstring="Jun";
                 break;
		case 7 : monthstring="Jul";
                 break;
		case 8 : monthstring="Aug";
                 break;
		case 9 : monthstring="Sep";
                 break;
		case 10 : monthstring="Oct";
                 break;
		case 11 : monthstring="Nov";
                  break;
		case 12 : monthstring="Dec";
                  break;
        default : monthstring="Invalid Month";
                  
               
		}
		System.out.println(monthstring);
		
		/*
		 * if(month=1)
		 * {
		 * System.out.println(monthstring);
		 * }
		 * else if(month=2)
		 * {
		 * System.out.println(monthstring);
		 * }
		 * else if(month=3)
		 * {
		 * System.out.println(monthstring);
		 * }
		 */
		
		
		

	}

}
