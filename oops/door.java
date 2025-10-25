public class door{
	String brand;
	String color;
	double length;
	
	//parameter constructors
	public door(){
		System.out.println("no-args const called..");
	}
	
	public door(String brand){
		this();
		this.brand=brand;
	}
	
	public door(String brand, String color){
		this(brand);
		this.color=color;
	}
	
	public door(String brand, String color, double length){
		this(brand, color);
		this.length=length;
	}
	
	//copy constructor
	public door(door doors){
		this(doors.brand,doors.color,doors.length);	
	}
	
	//not a constructor, normal method
	public void display(){
		System.out.println("Brand:"+this.brand+", color:"+this.color+",Length:"+this.length);
	}
}