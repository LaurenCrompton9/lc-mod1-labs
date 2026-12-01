package labs6;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Account newAccount = new Account(16, 100.00, "Jack");
		
		try{newAccount.withdraw(50);
		System.out.println(newAccount.getDetails());
		newAccount.withdraw(60);
		} catch(IllegalArgumentException e) {
			System.out.println("You do not have enough money.");
		} finally {
			newAccount.close();
		}
	}

}
