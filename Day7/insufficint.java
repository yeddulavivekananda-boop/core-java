package Day7;

class InsuficientBalanceException extends Exception {
	InsuficientBalanceException(String message) {
		super(message);
	}
}

public class insufficint {
	static void withdraw(int balance, int amount) throws InsuficientBalanceException {
		if (amount > balance) {
			throw new InsuficientBalanceException("insufficient balance");
		}
		System.out.println("Withdraw complete");
	}

	public static void main(String[] args) {
		int bal = 1000;
		try {
			withdraw(bal, 5000);

		} catch (InsuficientBalanceException e) {
			System.out.println(e.getMessage());
		}
	}
}
