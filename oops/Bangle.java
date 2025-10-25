public class Bangle{
	double size;
	String color;
	double price;
	
	//parameter constructors
	public Bangle(){
		System.out.println("no-args const called..");
	}
	
	public Bangle(double size){
		this();
		this.size=size;
	}
	
	public Bangle(double size, String color){
		this(size);
		this.color=color;
	}
	
	public Bangle(double size, String color, double price){
		this(size, color);
		this.price=price;
	}
	
	//copy constructor
	public Bangle(Bangle Bangles){
		this(Bangles.size,Bangles.color,Bangles.price);	
	}
	
	//not a constructor, normal method
	public void display(){
		System.out.println("Size:"+this.size+", color:"+this.color+",Price:"+this.price);
	}
}