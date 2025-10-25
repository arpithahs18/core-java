class gardenRunner{
	public static void main(String [] args){
	garden gardens=new garden("adyar garden");
	gardens.display();
	
	garden gardens1=new garden("palemar garden","kadri park");
	gardens1.display();
	
	garden gardens2=new garden("pilikula lake garden","tagore park", "green");
	gardens2.display();
	
	garden gardens3=new garden(gardens2);
	gardens3.display();
	}
}