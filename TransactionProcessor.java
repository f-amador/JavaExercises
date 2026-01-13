

public class TransactionProcessor {

	public static boolean authorizePurchase(int accountBalance, int purchaseAmount) {
		if (accountBalance >= purchaseAmount) {
			return true;
		}
		return false;
	}

	public static void main(String[] args) {
		System.out.println("Tesing for 1000 accountBalance and 500 purchaseAmount: ");
		boolean approved = authorizePurchase( 1000, 500);
		System.out.print(approved);
	}
}
