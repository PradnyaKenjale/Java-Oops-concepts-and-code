package javaOOP;

/*
 * Types of Inheritance
 * Is-A Relationship : Its depends on Inheritance,When there is extends or implement keyword in the class deceleration in java,then the specific class said to be following the Is-A relationship 
 * Has-A Relationship : Is also known as Composition . An instance of another class has a reference to an instance of another class or an instance of same class.
 * Aggregation : It is a term which is used to refer one way relationship between two objects.Its represent Has-A relationship
 * Super Keyword - access parent class Constructor, Instance Variable and Methods
 * 
 */

public class InheritanceJava {
	
/*
 * A class that is derived from another class is called a SubClass/ChildClass/DerivedClass.
 * The Class from which the subclass is derived is called a SuperClass/ParentClass/BaseClass.
 * 
 */
	
	public static void main(String[] args) {
		
		
		MountainBicycle mObj=new MountainBicycle(2,40,20,3); 
		mObj.setCadence(50); // access/call parent class method using child class object.
		
		DirtBicycle dObj=new DirtBicycle(130,3,60,40,5); 
		dObj.setGroundClearance(135); // access/call parent class method using child class object.
		dObj.setCadence(70); // call Bicycle method
		dObj.setHight(5); // call MountainBicycle method  
		
		
		ChildBicycle cObj=new ChildBicycle(1,1,10,5);
		GerneralBicycle gObj=new GerneralBicycle(3,40,20);
		cObj.setCarrageWidth(1);
		cObj.setCarrageHeight(2);
		cObj.setCadence(5); // call method from parent class
		gObj.setCarrageWidth(4);
		gObj.applyBreak(2); //  // call method from parent class
		
		// Has-A Relationship
		BicycleLight bLightObj=new BicycleLight();
		ChildBicycle childObj=new ChildBicycle(1,1,10,5,bLightObj);
		childObj.instBicycleLight.backLight();
		
	} // end main()

} // end InheritanceJava class







class Bicycle // ParentClass
{
// Bicycle class fields
	int cadence;
	int gear;
	int speed;

	
//Constructor
	Bicycle(int startCadence,int startSpeed,int startGear)
	{
		this.gear=startGear;
		this.cadence=startCadence;
		this.speed=startSpeed;
		
	}// end Bicycle()
	
	
	Bicycle(int startCadence,int startSpeed)
	{
		
		this.cadence=startCadence;
		this.speed=startSpeed;
		
	}// end Bicycle()

	
//Class Methods
	void setCadence(int newValue)
	{
		this.cadence=newValue;
		
	}// end setCadence()
	
	
	void setGear(int newValue)
	{
		this.gear=newValue;
		
	}// end setGear()
	
	
	void applyBreak(int decrementSpeed)
	{
		this.speed=decrementSpeed;
		
	} // end applyBreak()
	
	
	void speedUp(int incrementSpeed)
	{
		this.speed=incrementSpeed;
		
	} // end speedUp()
	
	
} // end Bicycle class


/* Single Inheritance  : one parent & one child  i.e. parent->child */

class MountainBicycle extends Bicycle // SubClass
{
	int seatHeight;
	
	MountainBicycle(int startHeight,int startCadence,int startSpeed,int startGear)
	{
		super(startCadence,startSpeed,startGear);
		seatHeight=startHeight;
		//super.applyBreak(20);
		//int z=super.cadence;
		
	}// end MountainBicycle()
	
	void setHight(int newValue)
	{
		this.seatHeight=newValue;
	}// end setHight()
	
} // end MountainBicycle class



/* Multilevel Inheritance   :  every child have one parent i.e. parent->child1->child2 */

class DirtBicycle extends MountainBicycle
{
int  groundClearance;
	
   DirtBicycle(int startGroundClearance,int startHeight,int startCadence,int startSpeed,int startGear)
	{
		super(startHeight,startCadence,startSpeed,startGear);
		this.groundClearance=startGroundClearance;
		//super.applyBreak(20);
		//int z=super.cadence;
		
	}// end DirtBicycle()
	
	void setGroundClearance(int newValue)
	{
		this.groundClearance=newValue;
	}// end setGrounClearance()
	
	
}// end DirtBicycle class



/* Hierarchical Inheritance   :  Parent have more than one child i.e. parent->child1  & parent->child2  */

class GerneralBicycle extends Bicycle
{
int carrageWidth;

	
GerneralBicycle(int startCarrageWidth,int startCadence,int startSpeed)
	{
		super(startCadence,startSpeed);
		this.carrageWidth=startCarrageWidth;
		//super.applyBreak(20);
		//int z=super.cadence;
		
	}// end MountainBicycle()
	
	void setCarrageWidth(int newValue)
	{
		this.carrageWidth=newValue;
	}// end setCarrageWidth()
	
} // end GerneralBicycle class


class ChildBicycle extends Bicycle
{
	int carrageWidth;
	int carrageHeight;
	
	ChildBicycle(int startCarrageHeight,int startCarrageWidth,int startCadence,int startSpeed)
	{
		super(startCadence,startSpeed);
		this.carrageWidth=startCarrageWidth;
		this.carrageHeight=startCarrageHeight;
		//super.applyBreak(20);
		//int z=super.cadence;
		
	}// end MountainBicycle()
	
	
	void setCarrageWidth(int newValue)
	{
		this.carrageWidth=newValue;
	}// end setCarrageWidth()
	
	
	void setCarrageHeight(int newValue)
	{
		this.carrageHeight=newValue;
	}// end setCarrageHeight()
	
	
	// Has-A Relationship 
	BicycleLight instBicycleLight;
	ChildBicycle(int startCarrageHeight,int startCarrageWidth,int startCadence,int startSpeed,BicycleLight light)
	{
		super(startCadence,startSpeed);
		this.carrageWidth=startCarrageWidth;
		this.carrageHeight=startCarrageHeight;
		this.instBicycleLight=light;
		//super.applyBreak(20);
		//int z=super.cadence;
		
	}// end MountainBicycle()
	
	
} // end ChildBicycle class



class BicycleLight
{
	void frontLight()
	{
		System.out.println("Install Front Light");
	}
	
	void backLight()
	{
		System.out.println("Install Back Light");
	}
} // end BicycleLight class








