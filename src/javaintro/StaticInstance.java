package javaintro;

public class StaticInstance {
	static int static_num=100;
	int num=100;
	
	StaticInstance()
	{
		num++;
		System.out.println("Num="+num);
		static_num++;
		System.out.println("Static_Num="+static_num);
		
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       StaticInstance obj1=new StaticInstance();
       StaticInstance obj2=new StaticInstance();
       StaticInstance obj3=new StaticInstance();
       
	}

}
