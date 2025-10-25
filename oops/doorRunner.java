class doorRunner{
	public static void main(String [] args){
	door doors=new door("pella");
	doors.display();
	
	door doors1=new door("tata pravesh","brown");
	doors1.display();
	
	door doors2=new door("Greenply","brown", 30);
	doors2.display();
	
	door doors3=new door(doors2);
	doors3.display();
	}
}