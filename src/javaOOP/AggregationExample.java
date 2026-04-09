package javaOOP;

public class AggregationExample {

	public static void main(String[] args) {
		
		Author autherObj=new Author("Premchand",65,"Madhya Pradesh");
		Book bookObj=new Book("Kahani",450,autherObj);
		
		// Book details 
		System.out.println("Book name :"+bookObj.name);
		System.out.println("Book Price :"+bookObj.price);
		
		// Author Details
		System.out.println("Book Author Name :"+bookObj.auther.authorName);
		System.out.println("Book Author Age :"+bookObj.auther.age);
		System.out.println("Book Author Located :"+bookObj.auther.location);
		
		
		

	} // end main()

} // end AggregationExample class





class Author
{
	String authorName;
	int age;
	String location;
	
	Author(String  name,int age,String location)
	{
		this.authorName=name;
		this.age=age;
		this.location=location;
	} // end constructor
	
} // end Author class



class Book
{
	String name;
	int price;
// Author details
	Author auther;
	
// Book Constructor
	Book(String name, int price,Author auther)
	{
		this.name=name;
		this.price=price;
		this.auther=auther;
		
	}//end Constructor
	
	
	
	
	
} // end Book class




















