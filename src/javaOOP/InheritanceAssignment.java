package javaOOP;


public class InheritanceAssignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Laptop obj = new Laptop(4,15,512,"Intel CORE");
		LaptopManufacturer obj1 = new LaptopManufacturer(101,"Asus Vivobook",4,15,512,"Intel");
		obj1.setRam(8);
		obj1.setScreensize(512);
		obj1.setScreensize(15, 15);
		obj1.setHdd(1024);
		obj1.setProcessor("Ryzon");
		obj1.setModelNo(1024543);
		obj1.setName("HP Pavillion");
		LaptopModels obj2 = new LaptopModels(111,"DELL Aspirant","Black","Intel CORE",obj);
		System.out.println("Model No :"+obj2.Model_id);
		System.out.println("Model Name :"+obj2.Model_name);
		System.out.println("Model Color :"+obj2.Model_color);
		System.out.println("Model Processor :"+obj2.Model_Processor);
		System.out.println("Laptop Processor :"+obj2.laptop.Processor);
		
	}

}

class Laptop
{
	int RAM;
	int Screensize;
	int HDD;
	String Processor;
	
	Laptop(int ram,int size,int storage,String processor)
	{
		this.RAM = ram;
		this.Screensize = size;
		this.HDD = storage;
		this.Processor = processor;
	}
	
	
	int setRam(int newram)
	{
		this.RAM = newram;
		int newvalue = this.RAM;
		System.out.println("RAM: "+newvalue);
		return newvalue;
	}
	
	int setScreensize(int dimensions)
	{
		this.Screensize = dimensions;
		int value = this.Screensize;
		System.out.println("SCREENSIZE: "+value);
		return value;
	}
	
	int setHdd(int storage)
	{
		this.HDD = storage;
		int value = this.HDD;
		System.out.println("HDD: "+value);

		return value;
	}
	
	String setProcessor(String processor)
	{
		this.Processor = processor;
		String value = this.Processor;
		System.out.println("Processor: "+value);
		return value;
	}
}

class LaptopManufacturer extends Laptop
{
	String name;
	int Modelno;
	
	LaptopManufacturer(int no,String laptopname,int ram,int size,int storage,String processor)
	{
		super(ram,size,storage,processor);
		this.name = laptopname;
		this.Modelno = no;
		super.setRam(ram);
		super.setHdd(storage);
		super.setProcessor(processor);
	}
	
	int setModelNo(int number)
	{
		this.Modelno = number;
		int value = this.Modelno;
		System.out.println("Modelno: "+value);
		return value;
	}
	
	String setName(String newname)
	{
		this.name = newname;
		String value = this.name;
		System.out.println("Name:"+value);
		return value;
	}
	//method Overloading
	int setScreensize(int length,int breadth)
	{
		int size = length * breadth;
		System.out.println("Screensize: "+size);
		return size;
	}
	
	//method Overriding
	int setScreensize(int dimensions)
	{
		this.Screensize = dimensions;
		int value = this.Screensize;
		System.out.println("ScreenSize:"+value);
		return value;
	}
	
}

class LaptopModels
{
	Laptop laptop;
	int Model_id;
	String Model_name;
	String Model_color;
	String Model_Processor;
	
	LaptopModels(int id,String name,String color,String processor,Laptop laptop)
	{
		this.Model_id = id;
		this.Model_name = name;
		this.Model_color = color;
		this.Model_Processor = processor;
		this.laptop = laptop;
	}
	
}
