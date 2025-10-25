public class dress{
	String name;
	String color;
	double price;
	
	//parameter constructors
	public dress(){
		System.out.println("no-args const called..");
	}
	
	public dress(String name){
		this();
		this.name=name;
	}
	
	public dress(String name, String color){
		this(name);
		this.color=color;
	}
	
	public dress(String name, String color, double price){
		this(name, color);
		this.price=price;
	}
	
	//copy constructor
	public dress(dress dresses){
		this(dresses.name,dresses.color,dresses.price);	
	}
	
	//not a constructor, normal method
	public void display(){
		System.out.println("name:"+this.name+", color:"+this.color+",Price:"+this.price);
	}
}