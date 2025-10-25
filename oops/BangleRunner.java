class BangleRunner{
	public static void main(String [] args){
	Bangle Bangles=new Bangle(2);
	Bangles.display();
	
	Bangle Bangles1=new Bangle(1.6,"green");
	Bangles1.display();
	
	Bangle Bangles2=new Bangle(1.9,"red", 100);
	Bangles2.display();
	
	Bangle Bangles3=new Bangle(Bangles2);
	Bangles3.display();
	}
}