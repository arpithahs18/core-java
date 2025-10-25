public class garden{
	String name;
	String park;
	String color;
	
	//parameter constructors
	public garden(){
		System.out.println("no-args const called..");
	}
	
	public garden(String name){
		this();
		this.name=name;
	}
	
	public garden(String name, String park){
		this(name);
		this.park=park;
	}
	
	public garden(String name, String park, String color){
		this(name, park);
		this.color=color;
	}
	
	//copy constructor
	public garden(garden gardens){
		this(gardens.name,gardens.park,gardens.color);	
	}
	
	//not a constructor, normal method
	public void display(){
		System.out.println("Name:"+this.name+", park:"+this.park+",color:"+this.color);
	}
}