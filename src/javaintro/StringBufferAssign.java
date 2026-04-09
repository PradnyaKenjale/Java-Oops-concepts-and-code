package javaintro;

import java.lang.StringBuffer;

public class StringBufferAssign {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("******************StringBuffer ********************"); 
		System.out.println("---------------------StringBuffer() ------------------------"); 
		StringBuffer sb1 = new StringBuffer();
		System.out.println("sb1.capacity() : "+sb1.capacity());
		sb1.ensureCapacity(30);    
	    System.out.println("sb1.capacity() : "+sb1.capacity()); 
		
	    System.out.println("----------------------StringBuffer(String str) -----------------------"); 
		StringBuffer sb2 = new StringBuffer("StringBuffer");
		System.out.println("sb2.capacity() : "+sb2.capacity()); 
		System.out.println("sb2.append(\" Hey \"): "+sb2.append(" Hey ")); 
		System.out.println("sb2.insert(2,\" insert me \") "+sb2.insert(2," insert me "));
		System.out.println("sb2.reverse() : "+sb2.reverse()); 
		System.out.println("sb2.replace(0,2,\"rrrrr\") "+sb2.replace(0,2,"rrrrr")); 
		System.out.println("sb2.reverse() lets reverse again : "+sb2.reverse()); 
		
		System.out.println("------------------StringBuffer(int size) ---------------------------"); 
		StringBuffer sb3 = new StringBuffer(12);
		System.out.println("sb3: "+sb3); 
		System.out.println("sb3.capacity() : "+sb3.capacity()); 
		System.out.println("sb3.append(345) : "+sb3.append(345));
		System.out.println("sb3: "+sb3); 
		System.out.println("sb3.insert(2,77) : "+sb3.insert(2,77));
		System.out.println("sb3.reverse() : "+sb3.reverse()); 
//		System.out.println("sb3.replace(0,2,333) : "+sb3.replace(0,2,333)); 
		
		System.out.println("----------------StringBuffer(charSequence []ch) -----------------------------"); 
		char[] ch= {'B','U','F','F','E','R'};
		StringBuffer sb7 = new StringBuffer();
		for(char chars: ch)   
		{  
		 
		sb7.append(chars);  
		}  
		System.out.println("sb7: "+sb7);
		System.out.println("sb7.capacity() : "+sb7.capacity()); 
		System.out.println("sb7.reverse() : "+sb7.reverse()); 
		sb7.ensureCapacity(30);    
	    System.out.println("sb1.capacity() : "+sb7.capacity()); 
		
		
		
	    System.out.println("================================================================");
	    
	    
		
		System.out.println("******************StringBuilder********************"); 
		System.out.println("------------------StringBilder()---------------------------"); 
		StringBuilder sb4 = new StringBuilder();
		System.out.println("sb4.capacity() : "+sb4.capacity());
		sb1.ensureCapacity(30);    
	    System.out.println("sb4.capacity() : "+sb4.capacity()); 
	    
	    System.out.println("--------------------StringBuilder(String str) -------------------------"); 
	    StringBuilder  sb5 = new StringBuilder ("Parameterized");
		System.out.println("sb5.capacity() : "+sb5.capacity()); 
		System.out.println("sb5.append(\" Hey \"): "+sb5.append(" Hey ")); 
		System.out.println("sb5.insert(2,\" insert me \") "+sb5.insert(2," insert me "));
		System.out.println("sb5.reverse() : "+sb5.reverse()); 
		System.out.println("sb5.replace(0,2,\"rrrrr\") "+sb5.replace(0,2,"rrrrr")); 
		System.out.println("sb5.reverse() lets reverse again : "+sb5.reverse()); 
		
		System.out.println("--------------------StringBuilder(int size) -------------------------"); 
		StringBuilder sb6 = new StringBuilder (12);
		System.out.println("sb6: "+sb6); 
		System.out.println("sb6.capacity() : "+sb6.capacity()); 
		System.out.println("sb6.append(345) : "+sb6.append(345));
		System.out.println("sb6: "+sb6); 
		System.out.println("sb6.insert(2,77) : "+sb6.insert(2,77));
		System.out.println("sb6.reverse() : "+sb6.reverse()); 
		
		System.out.println("-------------------StringBuilder(charSequence []ch)--------------------------"); 
		char[] ch2= {'B','U','I','L','D','E','R'};
		StringBuilder sb8 = new StringBuilder();
		for(char chars: ch2)   
		{  
		 
		sb8.append(chars);  
		}  
		System.out.println("sb8: "+sb8);
		System.out.println("sb8.capacity() : "+sb8.capacity()); 
		System.out.println("sb8.reverse() : "+sb8.reverse()); 
		sb8.ensureCapacity(30);    
	    System.out.println("sb8.capacity() : "+sb8.capacity()); 
		
		
		
		
		
		


	}

}
