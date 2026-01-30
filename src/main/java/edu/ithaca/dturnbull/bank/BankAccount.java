package edu.ithaca.dturnbull.bank;

public class BankAccount {

	private String email;
	private double balance;

	/**
	 * @throws IllegalArgumentException if email is invalid
	 */
	public BankAccount(String email, double startingBalance) {
		if (isEmailValid(email)) {
			this.email = email;
			this.balance = startingBalance;
		} else {
			throw new IllegalArgumentException("Email address: " + email + " is invalid, cannot create account");
		}
	}

	public double getBalance() {
		return balance;
	}

	public String getEmail() {
		return email;
	}

	/**
	 * @post reduces the balance by amount if amount is non-negative and smaller
	 *       than balance
	 */
	public void withdraw(double amount) throws InsufficientFundsException {
		if (amount <= balance) {
			balance -= amount;
		} else {
			throw new InsufficientFundsException("Not enough money");
		}
	}

	public static boolean isEmailValid(String email) {
		if (email == null || email.isEmpty())
			return false;

		// @ location
		int at = email.indexOf('@');
		if (at <= 0 || at != email.lastIndexOf('@') || at == email.length() - 1)
			return false;

		String local = email.substring(0, at), domain = email.substring(at + 1);

		// enforce no start/end or double periods and that every char is a
		// letter/digit/period
		if (local.startsWith(".") || local.endsWith(".") || local.contains(".."))
			return false;
		if (!local.chars().allMatch(c -> Character.isLetterOrDigit(c) || c == '.'))
			return false;

		// ensure there is a domain, it has only one period but not at end or start
		if (domain.isEmpty() || !domain.contains(".") || domain.startsWith(".") || domain.endsWith(".")
				|| domain.contains(".."))
			return false;

		// enforce every char is letter/digit/period
		if (!domain.chars().allMatch(c -> Character.isLetterOrDigit(c) || c == '.'))
			return false;

		// enforce tld(.com type) is at least 2 characters
		String tld = domain.substring(domain.lastIndexOf('.') + 1);
		return tld.length() >= 2;
	}
}
