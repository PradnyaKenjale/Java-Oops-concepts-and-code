package javaintro;
import java.util.Scanner;

public class AreaOfShapes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("1.Area of circle");
		System.out.println("2.Area of oval ");
		System.out.println("3.Area of triangle ");
		System.out.println("4.Area of rhombus :");
		System.out.println("5.Area of rectangle :");
		System.out.println("6.Area of trapezoid :");
		System.out.println("7.Area of pentagon :");
		System.out.println("8.Area of hexagon :");
		System.out.println("9.Area of octagon :");
	   float area;
       Scanner objSca=new Scanner(System.in);
       System.out.println("Enter number to find Area :");
       
       int num=objSca.nextInt();
       
       switch(num) 
       {
       case 1 : System.out.println("Area of circle :");
                System.out.println("Enter radius:");
                float radius=objSca.nextFloat();
                area=3.14f*radius*radius;
                System.out.println("Area of circle :"+area);
                break;
                
       case 2 : System.out.println("Area of oval :");
                System.out.println("Enter radius1:");
                float Radius1=objSca.nextFloat();
                System.out.println("Enter radius2:");
                float Radius2=objSca.nextFloat();
                area=3.14f*Radius1*Radius1;
                System.out.println("Area of oval :"+area);
                break;
                
       case 3 : System.out.println("Area of triangle :");
                System.out.println("Enter base:");
                float base=objSca.nextFloat();
                System.out.println("Enter height:");
                
                float height=objSca.nextFloat();
                area=0.5f*base*height;
                System.out.println("Area of triangle :"+area);
                break;
                
       case 4 : System.out.println("Area of rhombus :");
                System.out.println("Enter Diagonal1:");
                
                float diag1=objSca.nextFloat();
                System.out.println("Enter Diagonal2:");
                float diag2=objSca.nextFloat();
                area=0.5f*diag1*diag2;
                System.out.println("Area of rhombus :"+area);
                break;
                
       case 5 : System.out.println("Area of rectangle :");
                System.out.println("Enter Length:");
                float length=objSca.nextFloat();
                System.out.println("Enter Breadth:");
                float breadth=objSca.nextFloat();
                area=length*breadth;
                System.out.println("Area of rectangle :"+area);
                break;
                
       case 6 : System.out.println("Area of trapezoid :");
                System.out.println("Enter base1:");
                float base1=objSca.nextFloat();
                System.out.println("Enter base2:");
                float base2=objSca.nextFloat();
                System.out.println("Enter height:");
                float Height=objSca.nextFloat();  
                area=((base1+base2/2*Height));
                System.out.println("Area of trapezoid :"+area);
                break;
                
       case 7 : System.out.println("Area of pentagon :");
                System.out.println("Enter side:");
                float Side=objSca.nextFloat();
                System.out.println("Enter apothem:");
                float apothem=objSca.nextFloat();
                area=2.5f*Side*apothem;
                System.out.println("Area of pentagon :"+area);
                break;
                
       case 8 : System.out.println("Area of hexagon :");
                System.out.println("Enter side:");
                float sidee=objSca.nextFloat();
                area=2.6f*sidee*sidee;
                System.out.println("Area of hexagon :"+area);
                break;
                
       case 9 : System.out.println("Area of octagon :");
                System.out.println("Enter Side:");
                float Side1=objSca.nextFloat();
                area=2*(1+1.414f)*Side1*Side1;
                System.out.println("Area of octagon :"+area);
                break;
        
       default :System.out.println("Invalid choice");
                
                

       }
       
       
       
       }

}
