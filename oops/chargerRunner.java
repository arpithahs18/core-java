class chargerRunner{
	public static void main(String [] args){
	charger chargers=new charger("cpin");
	chargers.display();
	
	charger chargers1=new charger("cpin","white");
	chargers1.display();
	
	charger chargers2=new charger("cpin","black", 500);
	chargers2.display();
	
	charger chargers3=new charger(chargers2);
	chargers3.display();
	}
}