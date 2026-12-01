package labs6;

public class Account {
	int id;
	double balance;
	String owner;
	
	 Account(int id, double balance, String owner) {
		this.id = id;
		this.balance = balance;
		this.owner = owner;
		
	}
	void withdraw (double amount) {
		if (balance > amount) {
		balance = balance - amount;
		} else if (balance - amount < 0) {
			//System.out.println("You do not have enough money");
			throw new IllegalArgumentException("You do not have enough money");
			
		}
	}
	void deposit(double amount) {
		balance = balance + amount;
	}
	
	void close() {
		System.out.println("Account: " + id + " is now closed.");
	}
	
	String getDetails() {
		return "ID: " + id +
				", Owner: " + owner +
				", Balance: " + balance;
	}
}
