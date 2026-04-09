package javaintro;

public class Mult_Diamensional_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//multidiamensional array
		
		//datatype[first dimension][second dimension][Nth] arrayName=new datatype[the size of array]
		
		int[][] twoDia=new int[10][20];
		//it stores elements =10*20=200 elements
		
		int[][][] threedia=new int[10][20][30];
		//it stores elements =10*20*30=6000;
		
		String[][] names= {{"mr.","mrs.","miss."},{"pratik","sai","riya"}};
		//arrayname[rowindex][coloumnindex]
		System.out.println(names[0][0]+names[1][0]);
	}
		
}
