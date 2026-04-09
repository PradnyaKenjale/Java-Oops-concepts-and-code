package javaintro;
import java.util.Scanner;

public class KM_to_M_to_I_to_feet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner obj=new Scanner(System.in);
		System.out.println("Enter kilometer : ");
		float km=obj.nextInt();
		float M=km*1000;
		System.out.println("Kilometer to Meter : "+M);
		
		System.out.println("Enter Meter : ");
		float m=obj.nextInt();
		float Inch=m*39.37f;
		System.out.println("Meter to Inch :"+Inch);
		
		
		System.out.println("Enter Inch : ");
		float inch=obj.nextFloat();
		float feet=inch*0.0833f;
		System.out.println("Inch to Feet : "+feet);
		
	}

}
