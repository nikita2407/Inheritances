package company;

   public class main {
	
  public static void main(String[] args) {
		
		developer d = new developer();
		d.work(); //Parent method
		d.coding(); //child method
		System.out.println(d.companyName);
		

	}

}