class LaptopRunner{
	public static void main(String[] args){
	Laptop laptop1=new Laptop("lenova",80);
	System.out.println(laptop1.brand);
	System.out.println(laptop1.price);
	System.out.println(laptop1.getPrice());
	laptop1.display();
	laptop1.getPrice();
	}
}