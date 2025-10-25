class dressRunner{
	public static void main(String [] args){
	dress dresses=new dress("western");
	dresses.display();
	
	dress dresses1=new dress("classic","white");
	dresses.display();
	
	dress dresses2=new dress("western","black", 1500);
	dresses2.display();
	
	dress dresses3=new dress(dresses2);
	dresses3.display();
	}
}