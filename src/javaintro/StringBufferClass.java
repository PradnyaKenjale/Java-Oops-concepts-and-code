package javaintro;

import java.lang.StringBuffer;

public class StringBufferClass {
	/*
	 * StringBuffer Class is used to create mutable string object.
	 * StringBuffer() reserve space for 16 character
	 * StringBuffer(int size) takes an integer argument to set capacity of buffer
	 * StringBuffer(String str) it create stringbuffer object from specified string
	 * StringBuffer(charSequence []ch) it create stringbuffer object from charSequence array
	 * 
	 */

	public static void main(String[] args) {
		
		StringBuffer sb1=new StringBuffer("Hello");
		System.out.println(sb1);
		
		
		String str="Java"; //immutable
		System.out.println(str);
		
		
		//str.append("hi"); // can not change 
		
		sb1.append("hi");
		System.out.println(sb1);
		
		
// append() Method
		sb1.append(" How are you?");
		System.out.println(sb1);
		

// insert() Method
		sb1.insert(5,"  insert  ");
		System.out.println(sb1);
		
// reverse() Method
		sb1.reverse();
		System.out.println(sb1);
		
// capacity() Method
		System.out.println("sb1.capacity() : "+sb1.capacity());
		System.out.println("sb1.length() :"+sb1.length());
		
// ensureCapacity() Method
		 // newCapacity=(oldCapacity*2)+2
		StringBuffer sb2=new StringBuffer();
		System.out.println("sb2.capacity() : "+sb2.capacity()); // 16
		
		sb2.ensureCapacity(30); // grater than existing capacity
		System.out.println("sb2.capacity() :"+sb2.capacity()); //34 (16*2)+2=34
		
		

	} // end main()

} // end StringBufferClass






















