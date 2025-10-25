class Laptop{
	public String brand;
	public int price;
	
	public Laptop(){
		System.out.println("No-args constructor called...");
	}
	public Laptop(String brand){
		this.brand=brand;
	}
	public Laptop(String brand, int price){
		this.brand=brand;
		this.price=price;
	}
	
	public Laptop(Laptop laptop){
		this.brand=laptop.brand;
		this.price=laptop.price;
	}
	
	public void display(){
		System.out.println("Brand:"+this.brand+",price:"+this.price);
	}
	public int getPrice(){
		return this.price;
	}
}